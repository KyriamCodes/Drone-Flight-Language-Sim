package no.uio.aeroscript.ast.stmt;

import java.util.HashMap;
import java.util.List;

public class ProgramNode {
    private HashMap<String, Execution> executionTable = new HashMap<>();
    private final List<Execution> executions;

    public ProgramNode(List<Execution> executions) {
        this.executions = executions;
        for (Execution e : executions) executionTable.put(e.getId(), e);
    }

    public void validate() {
        for (Execution e : executions) {
            if (e.getNextId() != null && !executionTable.containsKey(e.getNextId()))
                throw new IllegalStateException("Unkown next execution: " + e.getNextId());
        }
    }

    public void execute() {
        Execution current = executions.stream()
                .filter(Execution::isStart).findFirst()
                .orElse(executions.getFirst());
        while (current != null) {
            current.execute();
            if (current.getNextId() == null) {
                current = null;
            }
            else {
                current = executionTable.get(current.getNextId());
            }
        }
    }

    public Execution getInitialExecution() {
        return executions.getFirst();
    }

    @Override
    public String toString() {
        return "ProgramNode{executions=" + executions + "}";
    }
}