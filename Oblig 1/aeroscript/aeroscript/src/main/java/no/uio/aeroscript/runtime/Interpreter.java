package no.uio.aeroscript.runtime;

import java.util.ArrayList;
import java.util.HashMap;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.expr.OperationNode;
import no.uio.aeroscript.ast.expr.PointNode;
import no.uio.aeroscript.ast.stmt.Execution;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.ast.expr.*;

public class Interpreter extends AeroScriptBaseVisitor<Object> {
    private HashMap<String, Execution> executionTable = new HashMap<>();

    /*
    @Override
    public Node visitProgram(AeroScriptParser.ProgramContext ctx){
        AeroScriptParser.ExpressionContext expr = ctx.expression(0);
        return visitExpression(expr);
    }
    */

    @Override 
    public ArrayList<Execution> visitProgram(AeroScriptParser.ProgramContext ctx) {
        ArrayList<Execution> executions = new ArrayList<Execution>();

        for (AeroScriptParser.ExecutionContext executionContext : ctx.execution()) {
            Execution execution = (Execution) visitExecution(executionContext);
            executions.add(execution);

            executionTable.put(execution.getId(), execution);
        }
        
        return executions;
    }

    @Override
    public Execution visitExecution(AeroScriptParser.ExecutionContext ctx) {
        String id = ctx.ID(0).getText();
        String nextId = null;

        if (((HashMap<String,Execution>) ctx.ID(0)).size() > 1) {
            nextId = ctx.ID(1).getText();
        }
        
        Execution execution = new Execution(id, nextId);
        for (AeroScriptParser.StatementContext statementContext : ctx.statement()) {
            Statement statement = (Statement) visitStatement(statementContext);
            execution.addStatement(statement);
        }

        return execution;
    }

    @Override
    public Node visitExpression(AeroScriptParser.ExpressionContext ctx) {


        if (ctx.RANDOM() != null) {
            return (Node) visitRange(ctx.range());
        }

        if (ctx.NEG() != null){
            return new OperationNode("NEG",
                    visitExpression(ctx.expression(0)));
        }

        //For operations:
        if (ctx.op() != null) {
            Node left = visitExpression(ctx.expression(0));
            Node right = visitExpression(ctx.expression(1));

            if((left instanceof PointNode) || right instanceof PointNode){
                return new PointNode(((String) visitOp(ctx.op())),left, right);

            }else {return new OperationNode(((String) visitOp(ctx.op())), left, right);}
        }   //turns the operator into a string and sends that into operation node


        if (ctx.LPAREN() != null) {
            return visitExpression(ctx.expression(0));
        }


        if (ctx.point() != null) {
            return (Node) visitPoint(ctx.point());
        }

        if (ctx.NUMBER() != null) {
            return new NumberNode(Float.parseFloat(ctx.NUMBER().getText()));
        }

        //if we get an argument that is not valid
        throw new IllegalArgumentException("\nFound no matching expression.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java'  visitExpression()\n");
    }

    @Override
    public Object visitOp(AeroScriptParser.OpContext ctx){
        if(ctx.PLUS() != null){return "PLUS";}
        if(ctx.MINUS() != null){return "MINUS";}
        if(ctx.TIMES() != null){return "TIMES";}
        if(ctx.DIVIDE() != null){return "DIVIDE";}
        if(ctx.MODULO() != null){return "MODULO";}

        //if we get an operator that is not valid
        throw new IllegalArgumentException("\nFound no matching expression.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java  visitOP()'\n");
    }

    @Override
    public Object visitRange(AeroScriptParser.RangeContext ctx){
        //For no range provided into random
        if (ctx == null){
            System.out.println("--- Has default range bounds, LOWER BOUND: 0 and UPPER BOUND: 120 ---");

            return new RangeNode();
        }

        //For 1 bound provided into random
        if (ctx.expression().size() == 1) {
            System.out.println("--- Has 1 range bound input, LOWER BOUND: 0 and UPPER BOUND: " + ctx.expression(0).getText() + " ---");

            return new RangeNode(
                    visitExpression(ctx.expression(0)));
        }

        //For 2 bounds provided into random
        if (ctx.expression().size() == 2) {
            System.out.println("--- Has 2 range bounds, LOWER BOUND: " + ctx.expression(0).getText()
                    + " and UPPER BOUND: " + ctx.expression(1).getText() + " ---");

            return new RangeNode(
                    visitExpression(ctx.expression(0)),
                    visitExpression(ctx.expression(1)));
        }

        throw new IllegalArgumentException("\nFound no matching expression.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java  visitRange()'\n");
    }

    @Override
    public Object visitPoint(AeroScriptParser.PointContext ctx){
        Node left = visitExpression(ctx.expression(0));
        Node right = visitExpression(ctx.expression(1));
        return new PointNode(left, right);


    }


}
