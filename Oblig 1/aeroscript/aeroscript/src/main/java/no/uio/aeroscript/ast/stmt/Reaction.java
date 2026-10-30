package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.type.Battery;

public class Reaction extends Statement {
    protected Event event;
    protected String newNextId;

    public Reaction(Battery battery, Event event, String newNextId) {
        super(battery);
        this.event = event;
        this.newNextId = newNextId;
    }

    public Event getEvent() {
        return event;
    }

    public String getNewNextId() {
        return newNextId;
    }

    public boolean matches(Event newEvent) {
        return event.matches(newEvent);
    }


    @Override
    public void typeCheck() {
        event.getEvent().typeCheck();
    }

    @Override
    public void execute() {
        //since we are not using this as a class that will do the execution, just hold onto the information,
        //we will not use execute here
        //we extend statement to hold onto the reaction for categorization-purposes
        //Its so that we can put it in the AST
    }
}
