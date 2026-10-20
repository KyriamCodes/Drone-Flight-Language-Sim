package no.uio.aeroscript.ast.stmt.reactions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class Obstacle extends Statement {

    public Obstacle(Battery battery) {
        super(battery);
    }

    public EventType execute() {
        //TODO
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
}
