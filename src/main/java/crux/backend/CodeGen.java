package crux.backend;

import com.sun.jdi.connect.Connector;
import crux.ast.SymbolTable.Symbol;
import crux.ir.*;
import crux.ir.insts.*;
import crux.printing.IRValueFormatter;

import java.util.*;

/**
 * Convert the CFG into Assembly Instructions
 */
public final class CodeGen extends InstVisitor {
  private final IRValueFormatter irFormat = new IRValueFormatter();
  private final Program p;
  private final CodePrinter out;
  private final HashSet<Instruction> emitted = new HashSet<>();
  private final LinkedHashMap<Variable, Integer> slotMap = new LinkedHashMap<>();

  public CodeGen(Program p) {
    this.p = p;
    out = new CodePrinter("a.s");
  }

  /**
   * It should allocate space for globals call genCode for each Function
   */
  public void genCode() {
    // Code here
    int[] labelCount = new int[] {0};
    Iterator<GlobalDecl> globalIterator = p.getGlobals();
    while (globalIterator.hasNext()) {
      GlobalDecl global = globalIterator.next();
      long bytes = global.getNumElement().getValue() * 8;
      out.printCode(String.format(".comm %s, %d, 8", global.getSymbol().getName(), bytes));
    }
    Iterator<Function> functionIterator = p.getFunctions();
    while(functionIterator.hasNext()) {
      genCode(functionIterator.next(), labelCount);
    }
    out.close();
  }

  /**
   * Generate code for a function
   * count is an array of size 1 that holds the current label count (closest thing to pass by reference in Java)
   * See Function.assignLabels for more details
   */
  private void genCode(Function f, int[] count) {
    currLabelMap = f.assignLabels(count);
    // Code here
    emitted.clear();
    slotMap.clear();

    for (LocalVar arg : f.getArguments()) {
      addSlot(arg);
    }
    HashSet<Instruction> seen = new HashSet<Instruction>();
    ArrayDeque<Instruction> toDo = new ArrayDeque<Instruction>();
    if (f.getStart() != null) {
      toDo.push(f.getStart());
      seen.add(f.getStart());
    }
    while (!toDo.isEmpty()) {
      Instruction inst = toDo.pop();
      if (inst instanceof AddressAt) {
        addSlot(((AddressAt) inst).getDst());
        LocalVar offset = ((AddressAt) inst).getOffset();
        if (offset != null)
          addSlot(offset);
      }
      else if (inst instanceof BinaryOperator) {
        BinaryOperator binaryOperator = (BinaryOperator)inst;
        addSlot(binaryOperator.getDst());
        addSlot(binaryOperator.getLeftOperand());
        addSlot(binaryOperator.getRightOperand());
      }
      else if (inst instanceof CompareInst) {
        CompareInst compareInst = (CompareInst) inst;
        addSlot(compareInst.getDst());
        addSlot(compareInst.getLeftOperand());
        addSlot(compareInst.getRightOperand());
      }
      else if (inst instanceof CopyInst) {
        CopyInst copyInst = (CopyInst) inst;
        addSlot(copyInst.getDstVar());
        Value source = copyInst.getSrcValue();
        if (source instanceof Variable)
          addSlot((Variable)source);
      }
      else if (inst instanceof JumpInst) {
        addSlot(((JumpInst) inst).getPredicate());
      }
      else if (inst instanceof LoadInst) {
        LoadInst loadInst = (LoadInst) inst;
        addSlot(loadInst.getDst());
        addSlot(loadInst.getSrcAddress());
      }
      else if (inst instanceof StoreInst) {
        StoreInst storeInst = (StoreInst) inst;
        addSlot(storeInst.getSrcValue());
        addSlot(storeInst.getDestAddress());
      }
      else if (inst instanceof CallInst) {
        CallInst callInst = (CallInst)inst;
        if (callInst.getDst() != null)
          addSlot(callInst.getDst());
        for (LocalVar param : callInst.getParams()) {
          addSlot(param);
        }
      }
      else if (inst instanceof ReturnInst) {
        addSlot(((ReturnInst) inst).getReturnValue());
      }
      else if (inst instanceof UnaryNotInst) {
        UnaryNotInst n = (UnaryNotInst) inst;
        addSlot(n.getDst());
        addSlot(n.getInner());
      }
      for (int i = 0; i < inst.numNext(); ++i) {
        Instruction next = inst.getNext(i);
        if (next != null && seen.add(next )) {
          toDo.push(next);
        }
      }
    }
    int stackSlots = slotMap.size();
    if ((stackSlots & 1) == 1) {
      stackSlots++;
    }
    out.printCode(String.format(".globl %s", f.getName()));
    out.printLabel(f.getName() + ":");
    out.printCode(String.format("enter $(8 * %d), $0", stackSlots));

    List<String> argRegisters = List.of("%rdi", "%rsi", "%rdx", "%rcx", "%r8", "%r9");
    List<LocalVar> args = f.getArguments();
    for (int i = 0; i < args.size(); ++i) {
      String dst = slot(args.get(i));
      if (i < argRegisters.size())
        out.printCode(String.format("movq %s, %s", argRegisters.get(i), dst));
      else {
        int srcOffset = 16 + 8 * (i - argRegisters.size());
        out.printCode(String.format("movq %d(%%rbp), %%r10", srcOffset));
        out.printCode(String.format("movq %%r10, %s", dst));
      }
    }
    emit(f.getStart());
  }

  private void printInstructionInfo(Instruction i) {
    String info = String.format("/* %s */", i.format(irFormat));
    out.printCode(info);
  }

  private HashMap<Instruction, String> currLabelMap;

  private void addSlot(Variable v) {
    slotMap.computeIfAbsent(v, k -> slotMap.size() + 1);
  }

  private String slot(Variable v) {
    return String.format("-%d(%%rbp)", 8 * slotMap.get(v));
  }

  private void emit(Instruction inst) {
    if (inst == null || emitted.contains(inst))
      return;
    emitted.add(inst);
    if (currLabelMap.get(inst) != null)
      out.printLabel(currLabelMap.get(inst) + ":");

    printInstructionInfo(inst);
    inst.accept(this);

    if (inst instanceof ReturnInst)
      return;

    if (inst instanceof JumpInst) {
      emit(inst.getNext(0));
      emit(inst.getNext(1));
      return;
    }

    if (inst.getNext(0) == null)
      return;
    if (emitted.contains(inst.getNext(0))) {
      String nextLabel = currLabelMap.get(inst.getNext(0));
      if (nextLabel != null)
        out.printCode(String.format("jmp %s", nextLabel));
      return;
    }
    emit(inst.getNext(0));
  }

  public void visit(AddressAt i) {
    if (i.getOffset() == null) {
      out.printCode(String.format("movq %s@GOTPCREL(%%rip), %%r10", i.getBase().getName()));
      out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
    }
    else {
      out.printCode(String.format("movq %s, %%r11", slot(i.getOffset())));
      out.printCode("imulq $8, %r11");
      out.printCode(String.format("movq %s@GOTPCREL(%%rip), %%r10", i.getBase().getName()));
      out.printCode("addq %r11, %r10");
      out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
    }
  }

  public void visit(BinaryOperator i) {
    switch (i.getOperator()) {
      case Add:
        out.printCode(String.format("movq %s, %%r10", slot(i.getLeftOperand())));
        out.printCode(String.format("addq %s, %%r10", slot(i.getRightOperand())));
        out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
        break;
      case Sub:
        out.printCode(String.format("movq %s, %%r10", slot(i.getLeftOperand())));
        out.printCode(String.format("subq %s, %%r10", slot(i.getRightOperand())));
        out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
        break;
      case Mul:
        out.printCode(String.format("movq %s, %%r10", slot(i.getLeftOperand())));
        out.printCode(String.format("imulq %s, %%r10", slot(i.getRightOperand())));
        out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
        break;
      case Div:
        out.printCode(String.format("movq %s, %%rax", slot(i.getLeftOperand())));
        out.printCode("cqto");
        out.printCode(String.format("idivq %s", slot(i.getRightOperand())));
        out.printCode(String.format("movq %%rax, %s", slot(i.getDst())));
        break;
    }
  }

  public void visit(CompareInst i) {
    out.printCode("movq $0, %r10");
    out.printCode("movq $1, %rax");
    out.printCode(String.format("movq %s, %%r11", slot(i.getLeftOperand())));
    out.printCode(String.format("cmp %s, %%r11", slot(i.getRightOperand())));
    switch (i.getPredicate()) {
      case GE:
        out.printCode("cmovge %rax, %r10");
        break;
      case GT:
        out.printCode("cmovg %rax, %r10");
        break;
      case LE:
        out.printCode("cmovle %rax, %r10");
        break;
      case LT:
        out.printCode("cmovl %rax, %r10");
        break;
      case EQ:
        out.printCode("cmove %rax, %r10");
        break;
      case NE:
        out.printCode("cmovne %rax, %r10");
        break;
    }
    out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
  }

  public void visit(CopyInst i) {
    Value src = i.getSrcValue();
    if (src instanceof IntegerConstant) {
      out.printCode(String.format("movq $%d, %%r10", ((IntegerConstant) src).getValue()));
    }
    else if (src instanceof BooleanConstant) {
      out.printCode(String.format("movq $%d, %%r10", ((BooleanConstant) src).getValue() ? 1 : 0));
    }
    else {
      out.printCode(String.format("movq %s, %%r10", slot((Variable) src)));
    }
    out.printCode(String.format("movq %%r10, %s", slot(i.getDstVar())));
  }

  public void visit(JumpInst i) {
    out.printCode(String.format("movq %s, %%r10", slot(i.getPredicate())));
    out.printCode("cmp $1, %r10");
    String trueLabel = currLabelMap.get(i.getNext(1));
    out.printCode(String.format("je %s", trueLabel));
  }

  public void visit(LoadInst i) {
    out.printCode(String.format("movq %s, %%r11", slot(i.getSrcAddress())));
    out.printCode("movq 0(%r11), %r10");
    out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
  }

  public void visit(NopInst i) {}

  public void visit(StoreInst i) {
    out.printCode(String.format("movq %s, %%r10", slot(i.getSrcValue())));
    out.printCode(String.format("movq %s, %%r11", slot(i.getDestAddress())));
    out.printCode("movq %r10, 0(%r11)");
  }

  public void visit(ReturnInst i) {
    out.printCode(String.format("movq %s, %%rax", slot(i.getReturnValue())));
    out.printCode("leave");
    out.printCode("ret");
  }

  public void visit(CallInst i) {
    List<LocalVar> params = i.getParams();
    List<String> argumentRegisters = List.of("%rdi", "%rsi", "%rdx", "%rcx", "%r8", "%r9");
    int extra = Math.max(0, params.size() - argumentRegisters.size());
    boolean pad = (extra & 1) == 1;
    if (pad)
      out.printCode("subq $8, %rsp");
    out.printCode("subq $32, %rsp");

    for (int index = params.size() - 1; index >= argumentRegisters.size(); --index) {
      out.printCode(String.format("movq %s, %%r10", slot(params.get(index))));
      out.printCode("pushq %r10");
    }
    for (int index = 0; index < params.size() && index < argumentRegisters.size(); ++index)
      out.printCode(String.format("movq %s, %s", slot(params.get(index)), argumentRegisters.get(index)));
    out.printCode(String.format("call %s", i.getCallee().getName()));
    if (extra > 0 || pad)
      out.printCode(String.format("addq $%d, %%rsp", 32 + (extra + (pad ? 1 : 0)) * 8));
    else
      out.printCode("addq $32, %rsp");
    if (i.getDst() != null)
      out.printCode(String.format("movq %%rax, %s", slot(i.getDst())));
  }

  public void visit(UnaryNotInst i) {
    out.printCode("movq $0, %r10");
    out.printCode("movq $1, %rax");
    out.printCode(String.format("movq %s, %%r11", slot(i.getInner())));
    out.printCode("cmp $0, %r11");
    out.printCode("cmove %rax, %r10");
    out.printCode(String.format("movq %%r10, %s", slot(i.getDst())));
  }
}
