package no.uio.aeroscript.ast.expr;
import no.uio.aeroscript.antlr.AeroScriptParser;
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
        Float leftNumber = (float) LEFT.evaluate();     //turns the nodes into usable numbers for us to do the operations

        //We do this before right number is evaluated to avoid evaluating null.
        switch (this.OPERATION) {case "NEG": return leftNumber * (-1);}

        Float rightNumber  = (float) RIGHT.evaluate();

        switch (this.OPERATION) {       //switches the operation to something java understands
            case "PLUS":
                return leftNumber + rightNumber;

            case "MINUS":
                return leftNumber - rightNumber;

            case "TIMES":
                return leftNumber * rightNumber;

            case "RANDOM":
                return new Range(leftNumber, rightNumber).randomRange();

            case "POINT":
                return new Point(leftNumber, rightNumber);

            default:
                throw new IllegalArgumentException("Invalid operation: " + OPERATION);
        }
    }
}
