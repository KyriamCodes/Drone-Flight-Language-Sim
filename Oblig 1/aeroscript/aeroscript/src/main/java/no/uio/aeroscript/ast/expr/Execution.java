package no.uio.aeroscript.ast.expr;

import java.util.List;
import java.util.ArrayList;

public class Execution extends Node{
    private final String startID;
    private final String endID;
    private final List<Statement> statements;

    public Execution(String startID, String endID){
        this.startID = startID;
        this.endID = endID;
        this.statements = new ArrayList<Statement>();
    }

    public void addStatement(Statement statement){
        statements.add(statement);
    }

    @Override
    public Object evaluate(){
        for (Statement statement : statements){
            statement.execute();
        }
        
        return null;
    }
}
