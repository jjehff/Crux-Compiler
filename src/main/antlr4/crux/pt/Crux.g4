grammar Crux;
program
 : declList EOF
 ;

declList
 : decl*
 ;

decl
 : varDecl
 | arrayDecl
 | funcDef
 ;

varDecl
 : Identifier ':' type ';'
 ;

arrayDecl
 : Identifier Open_bracket Integer Close_bracket Colon type Semicolon
 ;

funcDef
 : 'def' Identifier Open_paren paramList Close_paren (Arrow type)? stmtBlock
 ;

paramList
 : (param (Comma param)*)?
 ;

param
 : Identifier Colon type
 ;

stmtBlock
 : Open_brace stmtList Close_brace
 ;

stmtList
 : stmt*
 ;

stmt
 : varDecl | callStmt | assignStmt | ifStmt | forStmt | returnStmt | breakStmt | continueStmt
 ;

assignStmt
 : designator Assign expr0 Semicolon
 ;

assignStmtNoSemi
 : designator Assign expr0
 ;

callStmt
 : callExpr Semicolon
 ;

returnStmt
 : Return expr0 Semicolon
 ;

breakStmt
 : Break Semicolon
 ;

continueStmt
 : Continue Semicolon
 ;

ifStmt
 : If expr0 stmtBlock (Else stmtBlock)?
 ;

forStmt
 : For (assignStmt | Semicolon) (expr0)? Semicolon (assignStmtNoSemi)? stmtBlock
 ;

exprList
 : (expr0 (Comma expr0)*)?
 ;

expr0
 : expr1 (op0 expr1)?
 ;

expr1
 : expr2 | expr1 op1 expr2
 ;

expr2
 : expr3 | expr2 op2 expr3
 ;

expr3
 : Not expr3 | Open_paren expr0 Close_paren | designator | callExpr | literal
 ;

op0
 : Greater_equal | Lesser_equal | Not_equal | Equal | Greater_than | Less_than
 ;

op1
 : Add | Sub | Or
 ;

op2
 : Mul | Div | And
 ;

callExpr
 : Identifier Open_paren exprList Close_paren
 ;

designator
 : Identifier (Open_bracket expr0 Close_bracket)?
 ;

type
 : Identifier
 ;

literal
 : Integer
 | True
 | False
 ;

Integer
 : '0'
 | [1-9] [0-9]*
 ;

True: 'true';
False: 'false';
And : 'and';
Or : 'or';
Not : 'not';
Def : 'def';
If : 'if';
Else : 'else';
For : 'for';
Break : 'break';
Continue : 'continue';
Return : 'return';
Open_paren : '(';
Close_paren : ')';
Open_brace : '{';
Close_brace : '}';
Open_bracket : '[';
Close_bracket : ']';
Add : '+';
Sub : '-';
Mul : '*';
Div : '/';
Greater_equal : '>=';
Lesser_equal : '<=';
Not_equal : '!=';
Equal : '==';
Greater_than : '>';
Less_than : '<';
Assign : '=';
Comma : ',';
Colon : ':';
Semicolon : ';';
Arrow : '->';

Identifier
 : [a-zA-Z] [a-zA-Z0-9_]*
 ;

WhiteSpaces
 : [ \t\r\n]+ -> skip
 ;

Comment
 : '//' ~[\r\n]* -> skip
 ;

