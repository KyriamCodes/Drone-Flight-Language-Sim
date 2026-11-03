package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.typechecks.TypeError;

public class OperationNode extends Node {
    private final String OPERATION;
    private final Node LEFT;
    private final Node RIGHT;

    //For general use:
    public OperationNode(String operation, Node left, Node right) {
        this.OPERATION = operation;
        this.LEFT = left;
        this.RIGHT = right;
    }

    //For Neg (negatives):
    public OperationNode(String operation, Node left) {
        this.OPERATION = operation;
        this.LEFT = left;
        this.RIGHT = null;
    }

    @Override
    public Type typeCheck(){
        Type leftType = LEFT.typeCheck();

        if (leftType != Type.NUM) {
            throw new TypeError("Left operand is not a number for operator: " + OPERATION);
        }

        if(RIGHT != null) {
            Type rightType = RIGHT.typeCheck();

            if (rightType != Type.NUM) {
                throw new TypeError("Right operand is not a number for operator: " + OPERATION);
            }
        }

        return Type.NUM;

    }

    @Override
    public Object evaluate() {


        switch (OPERATION) {

            case "NEG":
                assert LEFT != null;
                return -asNumber(LEFT.evaluate());

            case "LPAREN":
                assert this.RIGHT != null;
                return "(" + this.RIGHT.evaluate();

            case "RPAREN":
                if(this.RIGHT == null){return ")";}
                else {return ")" + this.RIGHT.evaluate();}

            case "PLUS":
                assert LEFT != null;
                assert RIGHT != null;
                return asNumber(LEFT.evaluate()) + asNumber(RIGHT.evaluate());

            case "MINUS":
                assert LEFT != null;
                assert RIGHT != null;
                return asNumber(LEFT.evaluate()) - asNumber(RIGHT.evaluate());

            case "TIMES":
                assert LEFT != null;
                assert RIGHT != null;
                return asNumber(LEFT.evaluate()) * asNumber(RIGHT.evaluate());

            case "DIVIDE":
                assert LEFT != null;
                assert RIGHT != null;
                return asNumber(LEFT.evaluate()) / asNumber(RIGHT.evaluate());

            case "MODULO":
                assert LEFT != null;
                assert RIGHT != null;
                return asNumber(LEFT.evaluate()) % asNumber(RIGHT.evaluate());

            default:
                throw new IllegalStateException(
                        "Unknown operation: " + OPERATION
                );
        }
    }


    @Override       //uses the toString class to print out the expression for convenience
    public String toString() {  //now we don't have to create new variables or functions everywhere
        if (OPERATION.equals("NEG")) {
            return "-" + LEFT;
        }

        return LEFT + " " + OPERATION + " " + RIGHT;
    }
}
