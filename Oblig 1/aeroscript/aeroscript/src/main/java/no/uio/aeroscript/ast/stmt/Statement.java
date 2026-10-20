package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.type.Battery;

public abstract class Statement {
    protected final Battery battery;

    protected Statement(Battery battery) {
        this.battery = battery;
    }

    public abstract EventType execute();
}