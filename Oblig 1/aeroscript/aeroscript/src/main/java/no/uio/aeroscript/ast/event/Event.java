package no.uio.aeroscript.ast.event;

public class Event {
    protected EventType event;
    protected String message;

    public Event(EventType event, String message) {
        this.event = event;
        this.message = message;

    }

    public EventType getEvent() {
        return event;
    }

    public String getMessage() {
        return message;
    }


    public Event obstacle() {
        return new Event(EventType.OBSTACLE, null);
    }

    public Event lowBattery() {
        return new Event(EventType.LOW_BATTERY, null);
    }

    public Event message(String message) {
        return new Event(EventType.MESSAGE, message);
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
