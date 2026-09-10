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

    //For Neg:
    public OperationNode(String operation, Node left) {
        this.OPERATION = operation;
        this.LEFT = left;
        this.RIGHT = null;
    }


    @Override
    public Object evaluate() {
        switch (OPERATION) {
            case "NEG":
                return -asNumber(LEFT.evaluate());

            case "PLUS":
                return asNumber(LEFT.evaluate()) + asNumber(RIGHT.evaluate());

            case "MINUS":
                return asNumber(LEFT.evaluate()) - asNumber(RIGHT.evaluate());

            case "TIMES":
                return asNumber(LEFT.evaluate()) * asNumber(RIGHT.evaluate());

            case "RANDOM":
                return new Range(
                        asNumber(LEFT.evaluate()),
                        asNumber(RIGHT.evaluate())
                ).randomRange();

            case "POINT":
                return new Point(
                        asNumber(LEFT.evaluate()),
                        asNumber(RIGHT.evaluate())
                );

            default:
                throw new IllegalStateException(
                        "UNknown operation: " + OPERATION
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

        return LEFT + " " + OPERATION + " " + RIGHT;
    }
}
