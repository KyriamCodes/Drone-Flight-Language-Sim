package no.uio.aeroscript.ast.expr;
import no.uio.aeroscript.type.Point;
import no.uio.aeroscript.type.Range;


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

    //For Neg and 1 arg Random:
    public OperationNode(String operation, Node left) {
        this.OPERATION = operation;
        this.LEFT = left;
        this.RIGHT = null;
    }

    //For no arg Random
    public OperationNode(String operation) {
        this.OPERATION = operation;
        this.LEFT = null;
        this.RIGHT = null;
    }


    @Override
    public Object evaluate() {

        //For 2 arguments in RANDOM
        if(this.LEFT != null && this.RIGHT != null && this.OPERATION.equals("RANDOM")){
            return new Range(
                    asNumber(LEFT.evaluate()),
                    asNumber(RIGHT.evaluate())
            ).randomRange();
        }

        //For 1 argument in RANDOM
        if(this.LEFT != null && this.OPERATION.equals("RANDOM")){
            return new Range(
                asNumber(LEFT.evaluate())
            ).randomRange();
        }

        //For no arguments in RANDOM
        if(this.OPERATION.equals("RANDOM")) {
            return new Range().randomRange();
        }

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

            case "POINT":
                assert LEFT != null;
                assert RIGHT != null;
                return new Point(
                        asNumber(LEFT.evaluate()),
                        asNumber(RIGHT.evaluate())
                );

            default:
                throw new IllegalStateException(
                        "Unknown operation: " + OPERATION
                );
        }
    }

    private float asNumber(Object value) {
        if (!(value instanceof Number)) {
            throw new IllegalArgumentException(
                    "Expected a number, but got: " + value
            );
        }

        return ((Number) value).floatValue();
    }

    @Override       //uses the toString class to print out the expression for convenience
    public String toString() {  //now we don't have to create new variables or functions everywhere
        if (OPERATION.equals("NEG")) {
            return "-" + LEFT;
        }

        if (OPERATION.equals("RANDOM")){

            //For 2 arguments in RANDOM
            if(this.LEFT != null && this.RIGHT != null ){
                return OPERATION + " [" + LEFT + ", " + RIGHT + "] ";
            }
            //For 1 argument in RANDOM
            if(this.LEFT != null ){
                return OPERATION + " [" + LEFT + "]";
            }
            //For no arguments in RANDOM
            return OPERATION;
        }

        return LEFT + " " + OPERATION + " " + RIGHT;
    }
}
