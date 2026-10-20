package no.uio.aeroscript.ast.stmt.reactions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class Message extends Statement {
    private final String keyword;

    public Message(Battery battery, String keyword) {
        super(battery);
        this.keyword = keyword;
    }

    public String getKeyword() {
        return keyword;
    }
    
    public EventType execute() {
        //TODO
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }
}
