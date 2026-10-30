package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.Typechecks.Type;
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
    public Type typeCheck(){
        return Type.POINT;
    }


    @Override
    public Object evaluate() {
        Object leftVal = this.LEFT.evaluate();
        Object rightVal = this.RIGHT.evaluate();

        //If left value and right value in the point are numbers:
        if (leftVal instanceof Float f1 && rightVal instanceof Float f2){
            return new Point(asNumber(f1),asNumber(f2));
        }
         else throw new IllegalArgumentException("Invalid arguments to arithmetic operation");
    }

    public Object getPointObject(){
        return this.evaluate();
    }


    @Override       //uses the toString class to print out the expression for convenience
    public String toString() {  //now we don't have to create new variables or functions everywhere
        return  "Point( " + LEFT.toString() + ", " + RIGHT.toString() + " )";
        }


}
