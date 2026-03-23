package crux.ast.types;

import crux.ast.SymbolTable.Symbol;
import crux.ast.*;
import crux.ast.traversal.NullNodeVisitor;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * This class will associate types with the AST nodes from Stage 2
 */
public final class TypeChecker {
  private final ArrayList<String> errors = new ArrayList<>();

  public ArrayList<String> getErrors() {
    return errors;
  }

  public void check(DeclarationList ast) {
    var inferenceVisitor = new TypeInferenceVisitor();
    inferenceVisitor.visit(ast);
  }

  /**
   * Helper function, should be used to add error into the errors array
   */
  private void addTypeError(Node n, String message) {
    errors.add(String.format("TypeError%s[%s]", n.getPosition(), message));
  }

  /**
   * Helper function, should be used to record Types if the Type is an ErrorType then it will call
   * addTypeError
   */
  private void setNodeType(Node n, Type ty) {
    ((BaseNode) n).setType(ty);
    if (ty.getClass() == ErrorType.class) {
      var error = (ErrorType) ty;
      addTypeError(n, error.getMessage());
    }
  }

  /**
   * Helper to retrieve Type from the map
   */
  public Type getType(Node n) {
    return ((BaseNode) n).getType();
  }


  /**
   * This calls will visit each AST node and try to resolve it's type with the help of the
   * symbolTable.
   */
  private final class TypeInferenceVisitor extends NullNodeVisitor<Void> {
    Type returnType = new VoidType();

    @Override
    public Void visit(LiteralInteger literalInt) {
      setNodeType(literalInt, new IntType());
      return null;
    }

    @Override
    public Void visit(LiteralBoolean literalBool) {
      setNodeType(literalBool, new BoolType());
      return null;
    }

    @Override
    public Void visit(VariableAccess vAccess) {
      setNodeType(vAccess, vAccess.getSymbol().getType());

      return null;
    }

    @Override
    public Void visit(ArrayAccess access) {
      access.getIndex().accept(this);
      Type symbolType = access.getBase().getType();
      Type indexType = getType(access.getIndex());
      Type result = symbolType.index(indexType);
      setNodeType(access, result);

      return null;
    }

    @Override
    public Void visit(FuncCall funcCall) {
      var argTypes = funcCall.getArguments()
              .stream()
              .peek(expr -> expr.accept(this))
              .map(TypeChecker.this::getType)
              .collect(Collectors.toList());

      var funcType = funcCall.getCallee().getType();
      var result = funcType.call(new TypeList(argTypes));
      setNodeType(funcCall, result);
      return null;
    }

    @Override
    public Void visit(OperationExpression op) {
      if (op.getLeft() != null)
        op.getLeft().accept(this);
      if (op.getRight() != null)
        op.getRight().accept(this);

      Type left = (op.getLeft() != null) ? getType(op.getLeft()) : null;
      Type right = (op.getRight() != null) ? getType(op.getRight()) : null;
      Type result = new ErrorType("unknwon");

      switch (op.getOp()) {
        case ADD:
          result = left.add(right );
          break;
        case SUB:
          result = left.sub(right);
          break;
        case MULT:
          result = left.mul(right);
          break;
        case DIV:
          result = left.div(right);
          break;
        case LOGIC_AND:
          result = left.and(right);
          break;
        case LOGIC_OR:
          result = left.or(right);
          break;
        case LOGIC_NOT:
          result = left.not();
          break;
        case EQ:
        case NE:
        case LT:
        case LE:
        case GT:
        case GE:
          result = left.compare(right);
          break;
      }

      setNodeType(op, result);
      return null;
    }

    @Override
    public Void visit(Assignment assignment) {
      assignment.getLocation().accept(this);
      assignment.getValue().accept(this);

      Type destType = getType(assignment.getLocation());
      Type valueType = getType(assignment.getValue());
      Type result = destType.assign(valueType);
      setNodeType(assignment, result);

      return null;
    }

    @Override
    public Void visit(IfElseBranch branch) {
      branch.getCondition().accept(this);
      branch.getThenBlock().accept(this);
      branch.getElseBlock().accept(this);
      setNodeType(branch, new VoidType());

      return null;
    }

    @Override
    public Void visit(ForLoop loop) {
      if (loop.getInitialization() != null)
        loop.getInitialization().accept(this);
      if (loop.getCondition() != null)
        loop.getCondition().accept(this);
      if (loop.getIncrement() != null)
        loop.getIncrement().accept(this);
      loop.getBody().accept(this);
      setNodeType(loop, new VoidType());

      return null;
    }

    @Override
    public Void visit(FunctionDefinition funcDef) {
      Type funcType = funcDef.getSymbol().getType();
      returnType = ((FuncType)funcType).getRet();
      funcDef.getStatements().accept(this);
      setNodeType(funcDef, new VoidType());
      return null;
    }

    @Override
    public Void visit(Return ret) {
      if (ret.getValue() != null)
        ret.getValue().accept(this);
      else
        setNodeType(ret, new VoidType());

      setNodeType(ret, new VoidType());
      return null;
    }

    @Override
    public Void visit(StatementList statementList) {
      statementList.getChildren().forEach(stmt -> stmt.accept(this));
      setNodeType(statementList, new VoidType());
      return null;
    }

    @Override
    public Void visit(DeclarationList declList) {
      declList.getChildren().forEach(decl -> decl.accept(this));
      return null;
    }

    @Override
    public Void visit(VariableDeclaration decl) {
      setNodeType(decl, new VoidType());
      return null;
    }

    @Override
    public Void visit(ArrayDeclaration decl) {
      setNodeType(decl, new VoidType());
      return null;
    }

    @Override
    public Void visit(Break brk) {
      setNodeType(brk, new VoidType());
      return null;
    }

    @Override
    public Void visit(Continue cont) {
      setNodeType(cont, new VoidType());
      return null;
    }
  }
}
