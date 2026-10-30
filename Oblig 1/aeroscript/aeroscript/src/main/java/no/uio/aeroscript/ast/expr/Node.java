package no.uio.aeroscript.ast.expr;

import no.uio.aeroscript.Typechecks.Type;
import no.uio.aeroscript.type.TypeCheck;

public abstract class Node {
    public abstract Object evaluate();

    public abstract Type typeCheck();


    public float asNumber(Object value) {
        if (!(value instanceof Number)) {
            throw new IllegalArgumentException(
                    "Expected a number, but got: " + value
            );
        }

        return ((Number) value).floatValue();
    }
}
