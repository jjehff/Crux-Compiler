package crux.ir;

import crux.ast.SymbolTable.Symbol;
import crux.ast.*;
import crux.ast.traversal.NodeVisitor;
import crux.ast.types.*;
import crux.ir.insts.*;
import java.util.Stack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class InstPair {
  final Instruction start;
  final Instruction stop;
  final LocalVar value;

  InstPair(Instruction start, Instruction stop, LocalVar value) {
    this.start = start;
    this.stop = stop;
    this.value = value;
  }
  InstPair(Instruction start, Instruction stop) {
    this(start, stop, null);
  }

  InstPair(Instruction single) {
    this(single, single, null);
  }

  LocalVar getResultVar() {
    if (value != null)
      return value;
    if (stop instanceof CopyInst)
      return ((CopyInst)stop).getDstVar();
    if (stop instanceof LoadInst)
      return ((LoadInst)stop).getDst();
    if (stop instanceof BinaryOperator)
      return ((BinaryOperator)stop).getDst();
    if (stop instanceof CompareInst)
      return ((CompareInst) stop).getDst();
    if (stop instanceof UnaryNotInst)
      return ((UnaryNotInst)stop).getDst();
    if (stop instanceof CallInst)
      return ((CallInst)stop).getDst();
    return null;
  }
}


/**
 * Convert AST to IR and build the CFG
 */
public final class ASTLower implements NodeVisitor<InstPair> {
  private Program mCurrentProgram = null;
  private Function mCurrentFunction = null;

  private Map<Symbol, LocalVar> mCurrentLocalVarMap = null;

  private final Stack<NopInst> mBreakTarget    = new Stack<>();
  private final Stack<NopInst> mContinueTarget = new Stack<>();
  /**
   * A constructor to initialize member variables
   */
  public ASTLower() {}

  public Program lower(DeclarationList ast) {
    visit(ast);
    return mCurrentProgram;
  }

  @Override
  public InstPair visit(DeclarationList declList) {
    mCurrentProgram = new Program();
    for (Node child : declList.getChildren()) {
      child.accept(this);
    }
    return null;
  }

  /**
   * This visitor should create a Function instance for the functionDefinition node, add parameters
   * to the localVarMap, add the function to the program, and init the function start Instruction.
   */
  @Override
  public InstPair visit(FunctionDefinition funcDef) {
    Symbol funcSym = funcDef.getSymbol();
    FuncType funcType = (FuncType) funcSym.getType();
    mCurrentFunction = new Function(funcSym.getName(), funcType);
    mCurrentLocalVarMap = new HashMap<>();
    List<LocalVar> argVars = new ArrayList<>();

    for (Symbol param : funcDef.getParameters()) {
      LocalVar lVar = mCurrentFunction.getTempVar(param.getType(), param.getName());
      mCurrentLocalVarMap.put(param, lVar);
      argVars.add(lVar);
    }
    mCurrentFunction.setArguments(argVars);
    NopInst entry = new NopInst();
    mCurrentFunction.setStart(entry);

    InstPair body = funcDef.getStatements().accept(this);

    if (body != null) {
      entry.setNext(0, body.start);
      if (!(body.stop instanceof ReturnInst)) {
        Type returnType = funcType.getRet();
        LocalVar dummy = mCurrentFunction.getTempVar(returnType instanceof VoidType ? new BoolType() : returnType);
        body.stop.setNext(0, new ReturnInst(dummy));
      }
    }
    else {
      entry.setNext(0, new ReturnInst(mCurrentFunction.getTempVar(new BoolType())));
    }
    mCurrentProgram.addFunction(mCurrentFunction);
    mCurrentFunction = null;
    mCurrentLocalVarMap = null;
    return null;
  }

  @Override
  public InstPair visit(StatementList statementList) {
    if (statementList.getChildren().isEmpty()) {
      return new InstPair(new NopInst());
    }

    InstPair result = null;
    for (Node child : statementList.getChildren()) {
      if (child == null)
        continue;
      InstPair pair = child.accept(this);
      if (pair == null)
        continue;
      if (result == null) {
        result = pair;
      }
      else {
        result.stop.setNext(0, pair.start);
        result = new InstPair(result.start, pair.stop, pair.value);
      }
      if (result.stop instanceof  ReturnInst)
        break;
      if (result.stop instanceof JumpInst && result.stop.numNext() >= 2 && result.stop.getNext(1) != null)
        break;
    }
    if (result != null) {
      return result;
    }
    return new InstPair(new NopInst());
  }

  /**
   * Declarations, could be either local or Global
   */
  @Override
  public InstPair visit(VariableDeclaration varDecl) {
    Symbol sym = varDecl.getSymbol();
    if (mCurrentFunction == null) {
      mCurrentProgram.addGlobalVar(new GlobalDecl(sym, IntegerConstant.get(mCurrentProgram, 1)));
      return null;
    }

    LocalVar lVar = mCurrentFunction.getTempVar(sym.getType(), sym.getName());
    mCurrentLocalVarMap.put(sym, lVar);
    return new InstPair(new NopInst());
  }

  /**
   * Create a declaration for array and connected it to the CFG
   */
  @Override
  public InstPair visit(ArrayDeclaration arrayDecl) {
    Symbol symbol = arrayDecl.getSymbol();
    ArrayType arrayType = (ArrayType) symbol.getType();
    mCurrentProgram.addGlobalVar(new GlobalDecl(symbol, IntegerConstant.get(mCurrentProgram, arrayType.getExtent())));
    return null;
  }

  /**
   * LookUp the name in the map(s). For globals, we should do a load to get the value to load into a
   * LocalVar.
   */
  @Override
  public InstPair visit(VariableAccess name) {
    Symbol symbol = name.getSymbol();
    if (mCurrentLocalVarMap.containsKey(symbol)) {
      LocalVar lVar = mCurrentLocalVarMap.get(symbol);
      NopInst nop = new NopInst();
      return new InstPair(nop, nop, lVar);
    }

    AddressVar addressVar = mCurrentFunction.getTempAddressVar(symbol.getType());
    AddressAt addressAt = new AddressAt(addressVar, symbol);
    LocalVar dst  = mCurrentFunction.getTempVar(symbol.getType());
    LoadInst load = new LoadInst(dst, addressVar);
    addressAt.setNext(0, load);
    return new InstPair(addressAt, load);
  }

  /**
   * If the location is a VariableAccess to a LocalVar, copy the value to it. If the location is a
   * VariableAccess to a global, store the value. If the location is ArrayAccess, store the value.
   */
  @Override
  public InstPair visit(Assignment assignment) {
    InstPair rightPair = assignment.getValue().accept(this);
    LocalVar src = rightPair.getResultVar();
    Expression location = assignment.getLocation();

    if (location instanceof VariableAccess) {
      Symbol sym = ((VariableAccess) location ).getSymbol();
      if (mCurrentLocalVarMap.containsKey(sym)) {
        CopyInst copy = new CopyInst(mCurrentLocalVarMap.get(sym), src);
        rightPair.stop.setNext(0, copy);
        return new InstPair(rightPair.start, copy);
      }
      else {
        AddressVar addressVar = mCurrentFunction.getTempAddressVar(sym.getType());
        AddressAt addressAt = new AddressAt(addressVar, sym);
        StoreInst store = new StoreInst(src, addressVar);
        addressAt.setNext(0, store);
        rightPair.stop.setNext(0, addressAt);
        return new InstPair(rightPair.start, store);
      }

    }
    else if (location instanceof ArrayAccess) {
      ArrayAccess aa = (ArrayAccess) location;
      Symbol sym = aa.getBase();
      Type elem = ((ArrayType) sym.getType()).getBase();
      InstPair indexPair = aa.getIndex().accept(this);
      LocalVar indexVar = indexPair.getResultVar();
      AddressVar addressVar = mCurrentFunction.getTempAddressVar(elem);
      AddressAt addressAt = new AddressAt(addressVar, sym, indexVar);
      StoreInst store = new StoreInst(src, addressVar);

      indexPair.stop.setNext(0, addressAt);
      addressAt.setNext(0, rightPair.start);
      rightPair.stop.setNext(0, store);
      return new InstPair(indexPair.start, store);
    }
    return null;
  }

  /**
   * Lower a Call.
   */
  @Override
  public InstPair visit(FuncCall funcCall) {
    Symbol callee = funcCall.getCallee();
    FuncType funcType = (FuncType) callee.getType();
    List<LocalVar> argVars = new ArrayList<>();
    InstPair head = null;
    for (Expression arg : funcCall.getArguments()) {
      InstPair ap = arg.accept(this);
      argVars.add(ap.getResultVar());
      if (head == null) {
        head = ap;
      }
      else {
        head.stop.setNext(0, ap.start);
        head = new InstPair(head.start, ap.stop);
      }
    }
    CallInst call = (funcType.getRet() instanceof VoidType) ? new CallInst(callee, argVars) : new CallInst(mCurrentFunction.getTempVar(funcType.getRet()), callee, argVars);

    if (head == null)
      return new InstPair(call);
    head.stop.setNext(0, call);
    return new InstPair(head.start, call);
  }

  /**
   * to Handle Operations like Arithmetics and Comparisons Also to handle logical operations (and,
   * or, not)
   */
  @Override
  public InstPair visit(OperationExpression operation) {
    OperationExpression.Operation op = operation.getOp();

    if (op == OperationExpression.Operation.LOGIC_NOT) {
      InstPair operandPair = operation.getLeft().accept(this);
      LocalVar source = operandPair.getResultVar();
      LocalVar dst = mCurrentFunction.getTempVar(new BoolType());
      UnaryNotInst uni = new UnaryNotInst(dst, source);
      operandPair.stop.setNext(0, uni);
      return new InstPair(operandPair.start, uni);
    }

    if (op == OperationExpression.Operation.LOGIC_AND || op == OperationExpression.Operation.LOGIC_OR) {
      boolean isAnd = (op == OperationExpression.Operation.LOGIC_AND);
      InstPair leftPair = operation.getLeft().accept(this);
      LocalVar lVar = leftPair.getResultVar();
      JumpInst jump = new JumpInst(lVar);
      leftPair.stop.setNext(0, jump);
      LocalVar dst = mCurrentFunction.getTempVar(new BoolType());
      NopInst join = new NopInst();
      InstPair rightPair = operation.getRight().accept(this);
      LocalVar rVar = rightPair.getResultVar();
      CopyInst rvCopy = new CopyInst(dst, rVar);
      rightPair.stop.setNext(0, rvCopy);
      rvCopy.setNext(0, join);

      CopyInst scCopy = new CopyInst(dst, BooleanConstant.get(mCurrentProgram, !isAnd));
      scCopy.setNext(0, join);

      if (isAnd) {
        jump.setNext(0, scCopy);
        jump.setNext(1, rightPair.start);
      } else {
        jump.setNext(0, rightPair.start);
        jump.setNext(1, scCopy);
      }

      return new InstPair(leftPair.start, join, dst);
    }
    InstPair leftPair = operation.getLeft().accept(this);
    InstPair rightPair = operation.getRight().accept(this);
    LocalVar lVar = leftPair.getResultVar();
    LocalVar rightVar = rightPair.getResultVar();
    leftPair.stop.setNext(0, rightPair.start);

    Instruction resultInst;
    switch (op) {
      case ADD:
        resultInst = new BinaryOperator(BinaryOperator.Op.Add, mCurrentFunction.getTempVar(new IntType()),  lVar, rightVar);
        break;
      case SUB:
        resultInst = new BinaryOperator(BinaryOperator.Op.Sub, mCurrentFunction.getTempVar(new IntType()),  lVar, rightVar);
        break;
      case MULT:
        resultInst = new BinaryOperator(BinaryOperator.Op.Mul, mCurrentFunction.getTempVar(new IntType()),  lVar, rightVar);
        break;
      case DIV:
        resultInst = new BinaryOperator(BinaryOperator.Op.Div, mCurrentFunction.getTempVar(new IntType()),  lVar, rightVar);
        break;
      case GE:
        resultInst = new CompareInst(mCurrentFunction.getTempVar(new BoolType()), CompareInst.Predicate.GE, lVar, rightVar);
        break;
      case GT:
        resultInst = new CompareInst(mCurrentFunction.getTempVar(new BoolType()), CompareInst.Predicate.GT, lVar, rightVar);
        break;
      case LE:
        resultInst = new CompareInst(mCurrentFunction.getTempVar(new BoolType()), CompareInst.Predicate.LE, lVar, rightVar);
        break;
      case LT:
        resultInst = new CompareInst(mCurrentFunction.getTempVar(new BoolType()), CompareInst.Predicate.LT, lVar, rightVar);
        break;
      case EQ:
        resultInst = new CompareInst(mCurrentFunction.getTempVar(new BoolType()), CompareInst.Predicate.EQ, lVar, rightVar);
        break;
      case NE:
        resultInst = new CompareInst(mCurrentFunction.getTempVar(new BoolType()), CompareInst.Predicate.NE, lVar, rightVar);
        break;
      default:
        return null;
    }

    rightPair.stop.setNext(0, resultInst);
    return new InstPair(leftPair.start, resultInst);
  }


  /**
   * It should compute the address into the array, do the load, and return the value in a LocalVar.
   */
  @Override
  public InstPair visit(ArrayAccess access) {
    Symbol symbol = access.getBase();
    Type elem = ((ArrayType) symbol.getType()).getBase();
    InstPair indexPair = access.getIndex().accept(this);
    LocalVar indexVar = indexPair.getResultVar();
    AddressVar addressVar= mCurrentFunction.getTempAddressVar(elem);
    AddressAt addressAt = new AddressAt(addressVar, symbol, indexVar);
    LocalVar dst = mCurrentFunction.getTempVar(elem);
    LoadInst load = new LoadInst(dst, addressVar);
    indexPair.stop.setNext(0, addressAt);
    addressAt.setNext(0, load);
    return new InstPair(indexPair.start, load);
  }

  /**
   * Copy the literal into a tempVar
   */
  @Override
  public InstPair visit(LiteralBoolean literalBool) {
    LocalVar dst = mCurrentFunction.getTempVar(new BoolType());
    CopyInst copy = new CopyInst(dst, BooleanConstant.get(mCurrentProgram, literalBool.getValue()));
    return new InstPair(copy);
  }

  /**
   * Copy the literal into a tempVar
   */
  @Override
  public InstPair visit(LiteralInteger literalInt) {
    LocalVar dst = mCurrentFunction.getTempVar(new IntType());
    CopyInst copy = new CopyInst(dst, IntegerConstant.get(mCurrentProgram, literalInt.getValue()));
    return new InstPair(copy);
  }

  /**
   * Lower a Return.
   */
  @Override
  public InstPair visit(Return ret) {
    if (ret.getValue() == null)
      return new InstPair(new ReturnInst(mCurrentFunction.getTempVar(new BoolType())));

    InstPair valPair = ret.getValue().accept(this);
    ReturnInst returnInst = new ReturnInst(valPair.getResultVar());
    valPair.stop.setNext(0, returnInst);
    return new InstPair(valPair.start, returnInst);
  }

  /**
   * Break Node
   */
  @Override
  public InstPair visit(Break brk) {
    LocalVar condition = mCurrentFunction.getTempVar(new BoolType());
    CopyInst copy = new CopyInst(condition, BooleanConstant.get(mCurrentProgram, true));
    JumpInst jump = new JumpInst(condition);
    copy.setNext(0, jump);
    jump.setNext(1, mBreakTarget.peek());
    return new InstPair(copy, jump);
  }

  /**
   * Continue Node
   */
  @Override
  public InstPair visit(Continue cnt) {
    LocalVar condition = mCurrentFunction.getTempVar(new BoolType());
    CopyInst copy = new CopyInst(condition, BooleanConstant.get(mCurrentProgram, true));
    JumpInst jump = new JumpInst(condition);
    copy.setNext(0, jump);
    jump.setNext(1, mContinueTarget.peek());
    return new InstPair(copy, jump);
  }

  /**
   * Control Structures Make sure to correctly connect the branches and the join block
   */
  @Override
  public InstPair visit(IfElseBranch ifElseBranch) {
    InstPair conditionPair = ifElseBranch.getCondition().accept(this);
    JumpInst jump = new JumpInst(conditionPair.getResultVar());
    conditionPair.stop.setNext(0, jump);

    InstPair thenPair = ifElseBranch.getThenBlock().accept(this);
    NopInst join = new NopInst();

    jump.setNext(1, thenPair.start);
    if (!(thenPair.stop instanceof ReturnInst))
      thenPair.stop.setNext(0, join);

    StatementList elseBlock = ifElseBranch.getElseBlock();
    if (elseBlock != null) {
      InstPair elsePair = elseBlock.accept(this);
      jump.setNext(0, elsePair.start);
      if (!(elsePair.stop instanceof ReturnInst))
        elsePair.stop.setNext(0, join);
    }
    else {
      jump.setNext(0, join);
    }
    return new InstPair(conditionPair.start, join);
  }

  /**
   * ForLoop Structures Make sure to correctly connect the loop condition to the body
   */
  @Override
  public InstPair visit(ForLoop forLoop) {
    InstPair initPair = forLoop.getInitialization() != null ? forLoop.getInitialization().accept(this) : new InstPair(new NopInst());

    NopInst condEntry = new NopInst();
    initPair.stop.setNext(0, condEntry);

    InstPair conditionPair;
    if (forLoop.getCondition() != null) {
      conditionPair = forLoop.getCondition().accept(this);
    }
    else {
      LocalVar condVar = mCurrentFunction.getTempVar(new BoolType());
      CopyInst copy = new CopyInst(condVar, BooleanConstant.get(mCurrentProgram, true));
      conditionPair = new InstPair(copy, copy, condVar);
    }
    condEntry.setNext(0, conditionPair.start);
    JumpInst jump = new JumpInst(conditionPair.getResultVar());
    conditionPair.stop.setNext(0, jump);

    NopInst exitNop = new NopInst();

    NopInst incrEntry = new NopInst();
    InstPair incrPair = forLoop.getIncrement() != null ? forLoop.getIncrement().accept(this) : new InstPair(new NopInst());
    incrEntry.setNext(0, incrPair.start);
    incrPair.stop.setNext(0, condEntry);

    mBreakTarget.push(exitNop);
    mContinueTarget.push(incrEntry);

    InstPair bodyPair = forLoop.getBody().accept(this);

    mBreakTarget.pop();
    mContinueTarget.pop();

    jump.setNext(0, exitNop);
    jump.setNext(1, bodyPair.start);
    if (!(bodyPair.stop instanceof ReturnInst) && !(bodyPair.stop instanceof JumpInst && bodyPair.stop.numNext() >= 2 && bodyPair.stop.getNext(1) != null))
      bodyPair.stop.setNext(0, incrEntry);

    return new InstPair(initPair.start, exitNop);
  }
}
