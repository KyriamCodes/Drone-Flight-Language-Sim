package no.uio.aeroscript.ast.stmt;

import java.util.List;
import java.util.ArrayList;

public class ExecutionNode {
    private final String id;
    private final String nextId;
    private final List<Statement> statements;
    private final boolean start;

    public ExecutionNode(String id, String nextId, boolean start) {
        this.id = id;
        this.nextId = nextId;
        this.statements = new ArrayList<Statement>();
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


    public void execute(){
        for (Statement statement : statements) {
            statement.evaluate();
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