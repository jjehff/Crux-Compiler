package crux.ast.traversal;

import crux.ast.*;

public interface NodeVisitor<T> {
  T visit(ArrayAccess arrayAccess);

  T visit(ArrayDeclaration arrayDecl);

  T visit(Assignment assignment);

  T visit(Break brk);

  T visit(FuncCall funcCall);

  T visit(Continue cont);

  T visit(DeclarationList declList);

  T visit(FunctionDefinition funcDef);

  T visit(IfElseBranch ifElseBranch);

  T visit(LiteralBoolean literalBool);

  T visit(LiteralInteger literalInt);

  T visit(OperationExpression operation);

  T visit(Return ret);

  T visit(StatementList statementList);

  T visit(VariableAccess vaccess);

  T visit(VariableDeclaration varDecl);

  T visit(ForLoop forLoop);
}
