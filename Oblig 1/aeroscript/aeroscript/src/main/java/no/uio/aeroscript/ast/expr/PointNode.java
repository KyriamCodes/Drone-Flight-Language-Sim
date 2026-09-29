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
        if (leftVal instanceof Float f1 && rightVal instanceof Float f2){
            return new Point(f1,f2);
        }
        else throw new IllegalArgumentException("Invalid arguments to arithmetic operation");
    }



        /*
    @Override
    public Object evaluate() {

        if (OPERATION.equals("POINT")) {
            assert LEFT != null;
            assert RIGHT != null;
            return new Point(
                    asNumber(LEFT.evaluate()),
                    asNumber(RIGHT.evaluate())
            );
        }
        throw new IllegalStateException(
                "Unknown operation: " + OPERATION
        );
    }
*/

        private float asNumber(Object value) {
            if (!(value instanceof Number)) {
                throw new IllegalArgumentException(
                        "Expected a number, but got: " + value
                );
            }

            return ((Number) value).floatValue();
        }

        //The logic of how points are treated by operators.
        public Point pointMath(){

        }

        @Override       //uses the toString class to print out the expression for convenience
        public String toString() {  //now we don't have to create new variables or functions everywhere
            return new Point(
                asNumber(LEFT.evaluate()), 
                asNumber(RIGHT.evaluate())
            ).toString();
        }


}
