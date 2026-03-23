package crux.ast.traversal;

import crux.ast.*;

public abstract class DefaultNodeVisitor<T> implements NodeVisitor<T> {
  protected abstract T visitDefault(Node node);

  @Override
  public T visit(ArrayAccess access) {
    return visitDefault(access);
  }

  @Override
  public T visit(ArrayDeclaration arrayDecl) {
    return visitDefault(arrayDecl);
  }

  @Override
  public T visit(Assignment assignment) {
    return visitDefault(assignment);
  }

  @Override
  public T visit(Break brk) {
    return visitDefault(brk);
  }

  @Override
  public T visit(FuncCall funcCall) {
    return visitDefault(funcCall);
  }

  @Override
  public T visit(Continue cont) {
    return visitDefault(cont);
  }

  @Override
  public T visit(DeclarationList declList) {
    return visitDefault(declList);
  }

  @Override
  public T visit(FunctionDefinition funcDef) {
    return visitDefault(funcDef);
  }

  @Override
  public T visit(IfElseBranch ifElseBranch) {
    return visitDefault(ifElseBranch);
  }

  @Override
  public T visit(LiteralBoolean literalBool) {
    return visitDefault(literalBool);
  }

  @Override
  public T visit(LiteralInteger literalInt) {
    return visitDefault(literalInt);
  }

  @Override
  public T visit(OperationExpression op) {
    return visitDefault(op);
  }

  @Override
  public T visit(Return ret) {
    return visitDefault(ret);
  }

  @Override
  public T visit(StatementList statementList) {
    return visitDefault(statementList);
  }

  @Override
  public T visit(VariableAccess vaccess) {
    return visitDefault(vaccess);
  }

  @Override
  public T visit(VariableDeclaration varDecl) {
    return visitDefault(varDecl);
  }

  @Override
  public T visit(ForLoop forLoop) {
    return visitDefault(forLoop);
  }
}
