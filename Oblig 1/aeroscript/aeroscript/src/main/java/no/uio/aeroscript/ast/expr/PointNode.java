package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.type.Point;

public class PointNode extends Node {
    private final String OPERATION;
    private final Node LEFT;
    private final Node RIGHT;


    public PointNode(String operation, Node left, Node right) {
        this.OPERATION = operation;
        this.LEFT = left;
        this.RIGHT = right;
    }

    //For general use:
    public PointNode(Node left, Node right) {
        this.OPERATION = null;
        this.LEFT = left;
        this.RIGHT = right;
    }

    //For PointMove
    public PointNode(Point p) {
        this.OPERATION = null;
        this.LEFT = new NumberNode(p.getX());
        this.RIGHT = new NumberNode(p.getY());
    }



    @Override
    public Object evaluate() {
        Object leftVal = this.LEFT.evaluate();
        Object rightVal = this.RIGHT.evaluate();

        //If left value and right value in the point are numbers:
        if (leftVal instanceof Float f1 && rightVal instanceof Float f2){
            return new Point(asNumber(f1),asNumber(f2));
        }
        //If left value and right value in the point are points:
        else if ((leftVal instanceof Point p1) && (rightVal instanceof Point p2)) {


            NumberNode xLeft = new NumberNode(p1.getX()) ;
            NumberNode xRight = new NumberNode(p2.getX());
            NumberNode yLeft = new NumberNode(p1.getY());
            NumberNode yRight = new NumberNode(p2.getY());


            OperationNode xOperation = new OperationNode(OPERATION, xLeft, xRight);
            OperationNode yOperation = new OperationNode(OPERATION, yLeft, yRight);
            PointNode newPoint = new PointNode(xOperation, yOperation);

            return newPoint.evaluate() ;

        } else throw new IllegalArgumentException("Invalid arguments to arithmetic operation");
    }

    public Object getPointObject(){
        return this.evaluate();
    }


    @Override       //uses the toString class to print out the expression for convenience
    public String toString() {  //now we don't have to create new variables or functions everywhere
        return  "Point( " + LEFT.toString() + ", " + RIGHT.toString() + " )";
        }


}
