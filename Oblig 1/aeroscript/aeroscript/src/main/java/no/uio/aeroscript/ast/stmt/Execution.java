package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.event.EventType;

import java.util.List;
import java.util.ArrayList;

public class Execution {
    private final String id;
    private final String nextId;
    private final List<Statement> statements;
    private final boolean start;
    private String messageKeyword = "";

    public Execution(String id, String nextId, boolean start) {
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

    public List getStatements() {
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

    public void execute(){
        for (Statement statement : statements) {
            System.out.println("\nAN EVENT SHOULD HAPPEN! \n");
            statement.execute();
        }
    }

    @Override
    public String toString() {
        ArrayList<String> list = new ArrayList<>();

        for (Statement s : statements){
            list.add(s.toString());
            list.add("    ");
        }

        return "Execution{" + "\nid='" + id +'\'' + ", \nstatements=" +
     list + ", \nnextId ='" + nextId + '\'' + '}';
    }
}
