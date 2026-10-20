package no.uio.aeroscript.ast.stmt.reactions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class LowBattery extends Statement {

    public LowBattery(Battery battery) {
        super(battery);
    }

    public EventType execute() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
}
