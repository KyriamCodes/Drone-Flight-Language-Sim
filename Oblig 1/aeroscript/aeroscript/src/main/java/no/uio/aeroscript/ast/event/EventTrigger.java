package no.uio.aeroscript.ast.event;

import no.uio.aeroscript.antlr.AeroScriptParser;

public class EventTrigger {
    protected EventType event;
    protected AeroScriptParser.ExecutionContext ctx;

    public EventTrigger(EventType event, AeroScriptParser.ExecutionContext ctx) {
        this.event = event;
        this.ctx = ctx;
    }

    public EventType getEvent() {
        return event;
    }

    public AeroScriptParser.ExecutionContext getCtx() {
        return ctx;
    }
}
