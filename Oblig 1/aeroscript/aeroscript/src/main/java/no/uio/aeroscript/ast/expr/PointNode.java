package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.Point;

public class PointNode extends Node {
    private final Node LEFT;
    private final Node RIGHT;


    //For general use:
    public PointNode(Node left, Node right) {
        this.LEFT = left;
        this.RIGHT = right;
    }

    @Override
    public Object evaluate() {
        Object leftVal = this.LEFT.evaluate();
        Object rightVal = this.RIGHT.evaluate();

        //If left value and right value in the point are numbers:
        if (leftVal instanceof Float f1 && rightVal instanceof Float f2){
            return new Point(f1,f2);
        }
        //If left value and right value in the point are points:
        else if ((leftVal instanceof PointNode) && (rightVal instanceof PointNode)) {

            return new Point(leftVal.getX() + rightVal.getX(), leftVal.getY() + rightVal.getY());

        } else throw new IllegalArgumentException("Invalid arguments to arithmetic operation");
    }


    @Override       //uses the toString class to print out the expression for convenience
    public String toString() {  //now we don't have to create new variables or functions everywhere
        return new Point(
                asNumber(LEFT.evaluate()),
                asNumber(RIGHT.evaluate())
            ).toString();
        }


}
