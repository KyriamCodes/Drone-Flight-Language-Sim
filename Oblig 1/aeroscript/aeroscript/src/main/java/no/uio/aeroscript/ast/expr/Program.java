package no.uio.aeroscript.ast.expr;

import java.util.ArrayList;
import java.util.List;

public class Program extends Node{
    private final List<Execution> executions;

    public Program(){
        executions = new ArrayList<>();
    }

    public void addExecution(Execution execution){
        executions.add(execution);
    }

    @Override
    public Object evaluate(){
        for (Execution execution : executions){
            execution.evaluate();
        }

        return null;
    }
}
