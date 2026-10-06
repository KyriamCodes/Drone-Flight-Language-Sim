package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.type.Battery;

public abstract class Statement extends Node {
    protected final Battery battery;

    protected Statement(Battery battery) {
        this.battery = battery;
    }
public abstract class Statement {
    public abstract void execute();
}