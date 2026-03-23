package crux.ast.traversal;

import crux.ast.*;

public class NullNodeVisitor<T> implements NodeVisitor<T> {
  @Override
  public T visit(ArrayAccess access) {
    return null;
  }

  @Override
  public T visit(ArrayDeclaration arrayDecl) {
    return null;
  }

  @Override
  public T visit(Assignment assignment) {
    return null;
  }

  @Override
  public T visit(Break brk) {
    return null;
  }

  @Override
  public T visit(FuncCall funcCall) {
    return null;
  }

  @Override
  public T visit(Continue cont) {
    return null;
  }

  @Override
  public T visit(DeclarationList declList) {
    return null;
  }

  @Override
  public T visit(FunctionDefinition funcDef) {
    return null;
  }

  @Override
  public T visit(IfElseBranch ifElseBranch) {
    return null;
  }

  @Override
  public T visit(LiteralBoolean literalBool) {
    return null;
  }

  @Override
  public T visit(LiteralInteger literalInt) {
    return null;
  }

  @Override
  public T visit(OperationExpression operation) {
    return null;
  }

  @Override
  public T visit(Return ret) {
    return null;
  }

  @Override
  public T visit(StatementList statementList) {
    return null;
  }

  @Override
  public T visit(VariableDeclaration varDecl) {
    return null;
  }

  @Override
  public T visit(VariableAccess vaccess) {
    return null;
  }

  @Override
  public T visit(ForLoop forLoop) {
    return null;
  }
}
