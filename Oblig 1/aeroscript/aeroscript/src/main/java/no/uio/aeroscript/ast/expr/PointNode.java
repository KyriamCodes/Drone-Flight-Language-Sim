package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.type.Point;
import no.uio.aeroscript.typechecks.TypeError;

public class PointNode extends Node {
    private final Node LEFT;
    private final Node RIGHT;


    public PointNode(Node left, Node right) {
        this.LEFT = left;
        this.RIGHT = right;
    }

    @Override
    public Type typeCheck(){

        //checks if LEFT and RIGHT is not a point or range, if it isn't it throws an error
        if(!(this.LEFT.typeCheck() == Type.NUM || this.LEFT.typeCheck() == Type.RANGE)){
            throw new TypeError("Left value of point is not a range or number, but a: "
                    + LEFT.typeCheck() );

        }

         if(!(this.RIGHT.typeCheck() == Type.NUM || this.RIGHT.typeCheck() == Type.RANGE)){
             throw new TypeError("Right value of point is not a range or number, but a: "
                     + RIGHT.typeCheck() );
         }

        return Type.POINT;
    }


    @Override
    public Object evaluate() {
        Object leftVal = this.LEFT.evaluate();
        Object rightVal = this.RIGHT.evaluate();

        //If left value and right value in the point are numbers:
        if (leftVal instanceof Float f1 && rightVal instanceof Float f2){   //checks if both LEFT and RIGHT are floats before we out them in a Point class
            return new Point(asNumber(f1),asNumber(f2));
        }
         else throw new IllegalArgumentException("Invalid arguments to arithmetic operation");
    }


    @Override       //uses the toString class to print out the expression for convenience
    public String toString() {  //now we don't have to create new variables or functions everywhere
        return  "Point( " + LEFT.toString() + ", " + RIGHT.toString() + " )";
        }


}
