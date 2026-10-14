package no.uio.aeroscript.ast.event;

import java.util.HashMap;

public class ReactionListHolder {
    protected HashMap<Integer, EventTrigger> holder = new HashMap<Integer, EventTrigger>();

    //todo: figure out how we are going to handle the IDs
    // and how both classes will share one while still keeping the unique
    public void addElement(int id, EventTrigger event) {
        holder.put(id, event);
    }

    public boolean isElementInList(int id) {
        return (holder.containsKey(id));
    }

    public EventTrigger getEventFromId(int id) {
        return (holder.get(id));
    }

    public void removeElement(int id) {
        holder.remove(id);
    }

    public void clearList() {
        holder.clear();
    }
}
