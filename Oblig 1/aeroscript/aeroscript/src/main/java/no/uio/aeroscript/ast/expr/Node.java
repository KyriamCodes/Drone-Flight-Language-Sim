package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.typechecks.Type;


public abstract class Node {
    public abstract Object evaluate();

    public abstract Type typeCheck();


    //checks if the node is a number. If it is, it returns its value
    public float asNumber(Object value) {
        if (!(value instanceof Number)) {
            throw new IllegalArgumentException(
                    "Expected a number, but got: " + value
            );
        }

        return ((Number) value).floatValue();
    }
}
