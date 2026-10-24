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
DIVIDE  : '/';
MODULO  : '%';
RANDOM  : 'random';
POINT   : 'point';
UNDERSCORE : '_';

// Keywords
NUMBER: [0-9]+('.'[0-9]+)?;
ID: [a-zA-Z]+;      //defines ID here to keep it organized

// Entry point
program : ((expression)+
|(execution)+
) EOF;

point : POINT LPAREN expression COMMA expression RPAREN;
range
: LSQUARE expression COMMA expression RSQUARE
| LSQUARE expression RSQUARE;

op : PLUS
| MINUS
| TIMES
| DIVIDE
| MODULO
;

expression:  NEG expression
| expression op expression
| RANDOM range?
| point
| NUMBER
| LPAREN expression RPAREN;

STARTSIGN: '->';

execution: STARTSIGN? ID LCURL (statement*)
 RCURL (STARTSIGN ID)?;

statement: action
| reaction;

reaction: 'on' event STARTSIGN ID;

event: 'obstacle'
| 'low' 'battery'
| 'message' LSQUARE ID RSQUARE;

action:  (acDock | acMove | acTurn | acAscend | acDecend)
('for' time = expression 'seconds'
| 'at' 'speed' speed = expression )
?;

acMove: 'move'
 ('to' point
 | 'by' expression);

 acDock: 'return' 'to' 'base';
 acTurn: 'turn' LPAREN? ('right' | 'left') RPAREN? 'by' expression;
 acAscend: 'ascend' 'by' expression;
 acDecend: ('descend' 'by' expression) | 'descend' 'to' 'ground';