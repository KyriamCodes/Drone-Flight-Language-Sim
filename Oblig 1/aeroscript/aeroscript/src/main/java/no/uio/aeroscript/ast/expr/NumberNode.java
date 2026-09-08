package no.uio.aeroscript.ast.expr;

public class NumberNode extends Node {
    private final Float NUMBER;

    public NumberNode(Float number) {
        this.NUMBER = number;
    }

    @Override
    public Float evaluate() {
        return NUMBER;
    }
}

