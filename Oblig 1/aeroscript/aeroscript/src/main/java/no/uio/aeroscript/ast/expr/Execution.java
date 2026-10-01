package no.uio.aeroscript.ast.expr;

import java.util.List;

import no.uio.aeroscript.ast.stmt.Statement;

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

    public String getStartID(){
        return startID;
    }

    public String getEndID(){
        return endID;
    }

    public List<Statement> getStatements(){
        return statements;
    }

    @Override
    public Object evaluate(){
        for (Statement statement : statements){
            statement.execute();
        }
        
        return null;
    }
}
