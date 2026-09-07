package no.uio.aeroscript.ast.expr;

import java.util.Random;

public class OperationNode extends Node {
    private final String operation;
    private final Node left;
    private final Node right;

    public OperationNode(String operation, Node left, Node right) {
        this.operation = operation;
        this.left = left;
        this.right = right;
    }

    @Override
    public Object evaluate() {
        Float leftNumber = (float) left.evaluate();     //turns the nodes into usable numbers for us to do the operations
        Float rightNumber  = (float) right.evaluate();

        switch (this.operation) {       //switches the operation to something java understands
            case "PLUS":
                return leftNumber + rightNumber;

            case "MINUS":
                return leftNumber - rightNumber;

            case "TIMES":
                return leftNumber * rightNumber;

            case "NEG":
                return leftNumber* (-1);

            case "RANDOM":
                return new Random().nextFloat(leftNumber, rightNumber);

            default:
                return null;
        }
    }
}
