package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.type.Battery;

import java.util.List;
import java.util.ArrayList;

public class Execution extends Statement{
    private final String id;
    private final String nextId;
    private final List<Statement> statements;
    private final boolean start;
    private String messageKeyword = "";

    public Execution(Battery battery, String id, String nextId, boolean start) {
        super(battery);
        this.id = id;
        this.nextId = nextId;
        this.statements = new ArrayList<>();
        this.start = start;
    }

    public void addStatement(Statement statement) {
        statements.add(statement);
    }

    public String getId() {
        return id;
    }

    public String getNextId() {
        return nextId;
    }

    public List<Statement> getStatements() {
        return statements;
    }

    public boolean isStart() {
        return start;
    }

    public void setMessageKeyword(String keyword) {
        this.messageKeyword = keyword;
    }

    public void receiveMessage(String param) {
        if (messageKeyword.equals(param)) {
            // TODO
            // fakk 
            // hvordan får jeg den til å gå til nextId og begynne å kjøre?
        }
        else {
            throw new IllegalArgumentException(
                "Command received: " + param + " does not match the expected command: " + messageKeyword
            );
        }
    }

    public String reactionList(Event event) {
        for (Statement statement : statements) {
            if (statement instanceof Reaction reaction
                    && reaction.matches(event)) {
                return reaction.getNewNextId();
            }
        }

        return null;
    }


    @Override
    public EventType execute() {
        for (Statement statement : statements) {
            if (statement == null){
                continue;
            }

            if (statement instanceof Reaction) {
                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.MESSAGE)){

                }

                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.OBSTACLE)){

                }

                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.LOW_BATTERY)){

                }
            }

            EventType eventType = statement.execute();

            if (eventType != null) {
                return eventType;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        ArrayList<String> list = new ArrayList<>();

        for (Statement s : statements){
            if(s != null) {
                list.add(s.toString());
                list.add("    ");
            }
        }

        return "Execution{" + "\nid='" + id +'\'' + ", \nstatements=" +
     list + ", \nnextId ='" + nextId + '\'' + '}';
    }
}
