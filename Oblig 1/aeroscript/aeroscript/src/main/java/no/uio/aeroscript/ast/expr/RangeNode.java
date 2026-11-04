package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.type.Range;
import no.uio.aeroscript.typechecks.TypeError;

public class RangeNode extends Node{
    private final Node LEFT;
    private final Node RIGHT;

    //For 2 arg Random:
    public RangeNode(Node left, Node right) {
        this.LEFT = left;
        this.RIGHT = right;
    }

    //For 1 arg Random:
    public RangeNode(Node left) {
        this.LEFT = left;
        this.RIGHT = null;
    }

    //For no arg Random
    public RangeNode() {
        this.LEFT = null;
        this.RIGHT = null;
    }


    @Override
    public Type typeCheck(){

        //Neither are null, check both:
        if(this.LEFT != null && this.RIGHT != null) {

            if (!(this.LEFT.typeCheck() == Type.NUM || this.LEFT.typeCheck() == Type.RANGE
            )) {
                throw new TypeError("Lower bound of range is not a number or range, but a: "
                        + LEFT.typeCheck());

            }

            if (!(this.RIGHT.typeCheck() == Type.NUM || this.RIGHT.typeCheck() == Type.RANGE)) {
                throw new TypeError("Upper bound of range is not a number or range, but a: "
                        + RIGHT.typeCheck());
            }
        }

        //Right is null, check Left:
        if(this.LEFT != null) {
            if (!(this.LEFT.typeCheck() == Type.NUM || this.LEFT.typeCheck() == Type.RANGE
            )) {
                throw new TypeError("Lower bound of range is not a number or range, but a: "
                        + LEFT.typeCheck());

            }
        }

//      Both are null or passed checks, valid input for range:
        return Type.RANGE;
    }


    @Override
    public Object evaluate(){

        if(this.LEFT != null && this.RIGHT != null){
            return new Range(
                    asNumber(LEFT.evaluate()),
                    asNumber(RIGHT.evaluate())
            ).randomRange();
        }

        //For 1 argument in RANDOM
        if(this.LEFT != null){
            return new Range(
                    asNumber(LEFT.evaluate())
            ).randomRange();
        }

        //For no arguments in RANDOM
        return new Range().randomRange();

    }


    @Override
    public String toString(){
       //For 2 arguments in RANDOM
        if(this.LEFT != null && this.RIGHT != null ){
            return "RANDOM [" + LEFT + ", " + RIGHT + "] ";
        }
        //For 1 argument in RANDOM
        if(this.LEFT != null ){
            return "RANDOM [" + LEFT + "]";
        }
        //For no arguments in RANDOM
        return "RANDOM";
    }

}
