package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.typechecks.Type;

public class NumberNode extends Node {
    private final Float NUMBER;

    public NumberNode(Float number) {
        this.NUMBER = number;
    }

    @Override
    public Type typeCheck() {
        return Type.NUM;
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

