grammar AeroScript;

@header {
package no.uio.aeroscript.antlr;
}

// Whitespace and comments added
WS           : [ \t\r\n\u000C]+ -> channel(HIDDEN);
COMMENT      : '/*' .*? '*/' -> channel(HIDDEN) ;
LINE_COMMENT : '//' ~[\r\n]* -> channel(HIDDEN) ;

LCURL   : '{';
RCURL   : '}';
LSQUARE : '[';
RSQUARE : ']';
LPAREN  : '(';
RPAREN  : ')';

SEMI    : ';';
COMMA   : ',';

NEG     : '--';
PLUS    : '+';
MINUS   : '-';
TIMES   : '*';
RANDOM  : 'random';
POINT   : 'point';

// Keywords
NUMBER: [0-9]+('.'[0-9]+)?;

// Entry point
program : (expression)* EOF;

expression:  NEG expression
| expression OP expression
| RANDOM range
| POINT point
| NUMBER
| '(' expression ')';

point : LSQUARE expression COMMA expression RSQUARE;
range : LPAREN expression COMMA expression RPAREN   ;

OP : PLUS
| MINUS
| TIMES ;