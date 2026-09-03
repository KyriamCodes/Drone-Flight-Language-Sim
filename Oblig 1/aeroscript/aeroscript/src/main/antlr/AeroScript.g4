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
// GAMMEL: NUMBER: '-'?[0-9]+('.'[0-9]+)?;
NUMBER: [0-9]+('.'[0-9]+)?;

// Entry point
program : (expression)* EOF;


expression:
    '--'expression 
    | expression op expression
    | 'random' range?
    | 'point' point
    | NUMBER
    | '('expression')'
    ;
    
    
range: '['expression','expression']'
    ;

point: '('expression','expression')'
    ;

op: '+'
    |'-'
    |'*'
    ;

NUMBER: INT | FLOAT ; //Defines int and float as undercategories of number.

INT : [0-9]* ;
FLOAT : [1-9][0-9]* '.' + [0-9]*[1-9];