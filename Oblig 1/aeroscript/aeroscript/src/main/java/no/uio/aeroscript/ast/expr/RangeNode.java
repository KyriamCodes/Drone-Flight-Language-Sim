package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.Typechecks.Type;
import no.uio.aeroscript.type.Range;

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
