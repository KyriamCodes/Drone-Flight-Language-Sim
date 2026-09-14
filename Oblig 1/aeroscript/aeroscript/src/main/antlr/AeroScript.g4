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

NEG     : 'neg';
PLUS    : '+';
MINUS   : '-';
TIMES   : '*';
RANDOM  : 'random';
POINT   : 'point';

// Keywords
NUMBER: [0-9]+('.'[0-9]+)?;

// Entry point
program : (expression)* EOF;

point : LPAREN expression COMMA expression RPAREN;
range
: LSQUARE expression COMMA expression RSQUARE
| LSQUARE expression RSQUARE;

op : PLUS
| MINUS
| TIMES ;

expression:  NEG expression
| expression op expression
| RANDOM range?
| POINT point
| NUMBER
| LPAREN expression RPAREN;
