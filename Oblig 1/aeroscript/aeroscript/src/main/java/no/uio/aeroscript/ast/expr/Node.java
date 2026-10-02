package no.uio.aeroscript.ast.expr;

public abstract class Node {
    public abstract Object evaluate();


    public float asNumber(Object value) {
        if (!(value instanceof Number)) {
            throw new IllegalArgumentException(
                    "Expected a number, but got: " + value
            );
        }

        return ((Number) value).floatValue();
    }
}
