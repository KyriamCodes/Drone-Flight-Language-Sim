package no.uio.aeroscript.ast.stmt;

import java.util.HashMap;
import java.util.List;

public class ProgramNode {
    private HashMap<String, ExecutionNode> executionTable = new HashMap<>();
    private final List<ExecutionNode> executions;

    public ProgramNode(List<ExecutionNode> executions) {
        this.executions = executions;
        for (ExecutionNode e : executions) executionTable.put(e.getId(), e);
    }

    public List<ExecutionNode> getExecutions() {
        return executions;
    }

    public void validate() {
        for (ExecutionNode e : executions) {
            if (e.getNextId() != null && !executionTable.containsKey(e.getNextId()))
                throw new IllegalStateException("Unkown next execution: " + e.getNextId());
        }
    }

    public void execute() {
        ExecutionNode current = executions.stream()
                .filter(ExecutionNode::isStart).findFirst()
                .orElse(executions.getFirst());
        while (current != null) {
            current.execute();
            current = current.getNextId() == null ? null : executionTable.get(current.getNextId());
        }
    }

    @Override
    public String toString() {
        return "ProgramNode{executions=" + executions + "}";
    }
}