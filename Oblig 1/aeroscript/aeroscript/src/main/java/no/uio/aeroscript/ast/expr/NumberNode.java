package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.Typechecks.Type;

public class NumberNode extends Node {
    private final Float NUMBER;

    public NumberNode(Float number) {
        this.NUMBER = number;
    }

    @Override
    public Type typeCheck() {
        return Type.NUM;
    }

    public float getNumber(){
        return NUMBER;
    }

    @Override
    public Float evaluate() {
        return NUMBER;
    }

    @Override
    public String toString() {
        return NUMBER.toString();
    }
}

