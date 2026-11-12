package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.runtime.REPL;

import java.util.HashMap;
import java.util.List;

public class ProgramNode {
    private final HashMap<String, Execution> executionTable = new HashMap<>();
    private final List<Execution> executions;
    protected Execution currentExecution;

    public ProgramNode(List<Execution> executions) {
        this.executions = executions;
        for (Execution e : executions) executionTable.put(e.getId(), e);
    }

    //Checks that all executions were read correctly by Interpreter.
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
        }
    }

    //Checks list of executions and sets the first execution to whichever
    //element holds the start-flag, or the first element in the list
    public void startExecution() {
        if (executions.isEmpty()) {
            throw new IllegalStateException("Program has no executions");
        }

        currentExecution = executions.stream()
                .filter(Execution::isStart).findFirst()
                .orElse(executions.getFirst());
    }

    //Executes the executions in order based on their nextID-flag.
    public void execute(REPL repl) {
        startExecution();

        int i = 0;

        while (currentExecution != null) {
            System.out.println("Iteration number:" + (i+=1));
            System.out.println("Execution: " + currentExecution);
            String executed = currentExecution.getId();
            currentExecution.execute(repl);
            if(currentExecution.getExiting()){
                break;
            }

            if((currentExecution.getId().equalsIgnoreCase(executed))){
                currentExecution = executionTable.get(currentExecution.getNextId());
            }
        }
    }

    //Typechecks every execution in the program
    public void typeCheck() {
        for (Execution execution : executions) {
            execution.typeCheck();
        }
    }

    //Used by REPL to get information out of the program. (For reactions)
    public synchronized boolean dispatch(Event event) {
        if (currentExecution == null) {
            startExecution();
        }

        String target = currentExecution.reactionList(event);

        if (target == null) {
            return false;
        }

        currentExecution = executionTable.get(target);
        return true;
    }

    @Override
    public String toString() {
        return "ProgramNode{executions=" + executions + "}";
    }
}