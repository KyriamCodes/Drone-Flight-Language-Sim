package no.uio.aeroscript.ast.event;

public class Event {
    protected EventType event;
    protected String message;
    protected String nexID;

    public Event(EventType event, String message, String nexID) {
        this.event = event;
        this.message = message;
        this.nexID = nexID;

    }

    public EventType getEvent() {
        return event;
    }

    public String getMessage() {
        return message;
    }

    public String getEventFlag(){return nexID; }

    public Event obstacle() {
        return new Event(EventType.OBSTACLE, null, nexID);
    }

    public Event lowBattery() {
        return new Event(EventType.LOW_BATTERY, null, nexID);
    }

    public Event message(String message) {
        return new Event(EventType.MESSAGE, message, nexID);
    }

    public boolean matches(Event newEvent) {
        if (event == newEvent.getEvent()){
            return false;
        }

        //have a separate check to see if the message is the same for both of the events
        if (event == EventType.MESSAGE) {
            return (this.message.equals(newEvent.message));
        }

        return true;
    }

    @Override
    public String toString() {
        if (event == EventType.MESSAGE) {
            return "type: message, with message: " + message;
        }

        return "event type: " + event.toString();
    }
}
