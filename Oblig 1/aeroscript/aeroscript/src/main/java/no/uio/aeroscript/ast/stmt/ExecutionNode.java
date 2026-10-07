
package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Node;

import java.util.List;
import java.util.ArrayList;

public class ExecutionNode {
    private final String id;
    private final String nextId;
    private final List<Node> statements;
    private final boolean start;

    public ExecutionNode(String id, String nextId, boolean start) {
        this.id = id;
        this.nextId = nextId;
        this.statements = new ArrayList<Node>();
        this.start = start;
    }

    public void addStatement(Node statement) {
        statements.add(statement);
    }

    public String getId() {
        return id;
    }

    public String getNextId() {
        return nextId;
    }

    public List<Node> getStatements() {
        return statements;
    }

    public boolean isStart() {
        return start;
    }

    public void execute(){
        for (Node statement : statements) {
            statement.evaluate();
        }
    }

    @Override
    public String toString() {
        return "Execution{" + "id='" + id +'\'' + ", statements=" + statements + ", nextId'" + nextId + '\'' + '}';
    }
}
