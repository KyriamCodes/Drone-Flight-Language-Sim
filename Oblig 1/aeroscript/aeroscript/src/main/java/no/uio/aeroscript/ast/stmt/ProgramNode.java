package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.runtime.REPL;

import java.util.HashMap;
import java.util.List;

public class ProgramNode {
    private HashMap<String, Execution> executionTable = new HashMap<>();
    private final List<Execution> executions;
    protected Execution currentExecution;


    public ProgramNode(List<Execution> executions) {
        this.executions = executions;
        for (Execution e : executions) executionTable.put(e.getId(), e);
    }


    //checks that all executions were read correctly
    public void validate() {
        for (Execution e : executions) {
            if (e.getNextId() != null
                    && !executionTable.containsKey(e.getNextId())) {
                throw new IllegalStateException(
                        "Unknown next execution: " + e.getNextId()
                );
            }

            for (Statement statement : e.getStatements()) {
                if (statement instanceof Reaction reaction
                        && !executionTable.containsKey(reaction.getNewNextId())) {
                    throw new IllegalStateException(
                            "Unknown reaction target: " + reaction.getNewNextId()
                    );
                }
            }
//            System.out.println(e.toString());
        }
    }

    public void startExecution() {
        if (executions.isEmpty()) {
            throw new IllegalStateException("Program has no executions");
        }

        currentExecution = executions.stream()
                .filter(Execution::isStart).findFirst()
                .orElse(executions.getFirst());
    }


    public void execute(REPL repl) {
        startExecution();

        while (currentExecution != null) {
            EventType eventType = currentExecution.execute(repl);
//
//            if (eventType != null) {
//                Event event = new Event(eventType, null);
//                    String reactionNextId = currentExecution.reactionList(event);
//
//                    if (reactionNextId == null) {
//                        throw new IllegalArgumentException(
//                                "this eventtype does not have an execution to it: " + eventType
//                        );
//                    }
//
//
//                currentExecution = executionTable.get(reactionNextId);
//
//            }

            if (currentExecution.getNextId() == null) {
                currentExecution.execute();
            }
            else {
                currentExecution = executionTable.get(currentExecution.getNextId());
            }
        }
    }

    //MISSING REACTION FOR MESSAGE!
    //Maybe also for obstacle
    public synchronized boolean dispatch(Event event) {
        if (currentExecution == null) {
            startExecution();
        }

        //TODO: DENNE BLE EMERGENCY LANDING (DENNE ENDRER CURRENTLY)
        String target = currentExecution.reactionList(event);

        if (target == null) {
            return false;
        }

        currentExecution = executionTable.get(target);
        //currentExecution.setNextId(executionTable.get(target).getId());
        return true;
    }


    @Override
    public String toString() {
        return "ProgramNode{executions=" + executions + "}";
    }
}