package no.uio.aeroscript.ast.expr;

public class NumberNode extends Node {
    private final Node NUMBER;

    public NumberNode(Node num) {
        NUMBER = num;
    }

    @Override
    public Float evaluate() {
        Float floatnumber = (float) NUMBER;
    }
}

