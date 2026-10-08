package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.expr.OperationNode;
import no.uio.aeroscript.ast.expr.PointNode;
import no.uio.aeroscript.ast.expr.*;
import no.uio.aeroscript.ast.stmt.ExecutionNode;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.ast.stmt.actions.AcAscend;
import no.uio.aeroscript.ast.stmt.actions.AcMoveDistance;
import no.uio.aeroscript.ast.stmt.actions.AcMovePoint;
import no.uio.aeroscript.ast.stmt.actions.AcTurn;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;

import java.util.ArrayList;
import java.util.List;

public class Interpreter extends AeroScriptBaseVisitor<Object> {
    Battery battery = new Battery();


    @Override
    public ProgramNode visitProgram(AeroScriptParser.ProgramContext ctx) {
        List<ExecutionNode> executions = new ArrayList<>();

        for (AeroScriptParser.ExecutionContext executionContext : ctx.execution()) {
            ExecutionNode execution = visitExecution(executionContext);
            executions.add(execution);
        }

        return new ProgramNode(executions);
    }

    @Override
    public ExecutionNode visitExecution(AeroScriptParser.ExecutionContext ctx) {
        String id = ctx.ID(0).getText();
        String nextId = ctx.ID().size() > 1 ? ctx.ID(1).getText() : null;
        boolean start = ctx.getChild(0).getText().equals("->");

        ExecutionNode node = new ExecutionNode(id, nextId, start);
        for (AeroScriptParser.StatementContext statementContext : ctx.statement()) {
            Statement statement = visitStatement(statementContext);
            node.addStatement(statement);
        }

        return node;
    }

    @Override
    public Statement visitStatement(AeroScriptParser.StatementContext ctx) {
        return visitAction(ctx.action());
    }

    @Override
    public Statement visitAction(AeroScriptParser.ActionContext ctx) {
        if(ctx != null){
            if (ctx.acDock() != null){
                return visitAcDock(ctx.acDock());

            } else if (ctx.acMove() != null){
                if(ctx.acMove().point() != null){
                    //THisones for point:
                    return visitAcMove(ctx.acMove());

                } else if (ctx.acMove().expression() != null){
                    //This one for meter
                    return visitAcMove(ctx.acMove());

                }


            }else if (ctx.acTurn() != null){
                return visitAcTurn(ctx.acTurn());

            }
            else if (ctx.acAscend() != null){
                return visitAcAscend(ctx.acAscend());

            }
            else if (ctx.acDecend() != null){
                //For meter descend:
                if(ctx.acDecend().expression() != null){
                    return visitAcDecend(ctx.acDecend());

                }else{
                    return visitAcDecend(ctx.acDecend());

                }

            }else{
                throw new IllegalArgumentException("\nFound no matching actionCTX.\n" +
                        "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                        ctx.getText() + "\nError in: 'Interpreter.java'  visitAction()\n");
            }

        }

    }

    @Override
    public AcAscend visitAcAscend(AeroScriptParser.AcAscendContext ctx) {
        //Node amount = visitExpression(ctx.expression());
        //System.out.println(amount);
        return new AcAscend("Ascend", List.of(visitExpression(ctx.expression())));
    }
 7
    @Override
    public Statement visitAcMove(AeroScriptParser.AcMoveContext ctx) {
        if (ctx.point() != null) {
            return new AcMovePoint(battery, (Point) visitPoint(ctx.point()));
        }


        return new AcMoveDistance(battery, visitExpression(ctx.expression()));
    }


    @Override
    public AcTurn visitAcTurn(AeroScriptParser.AcTurnContext ctx) {
        //Node amount = visitExpression(ctx.expression());
        //System.out.println(amount);
        String type;
        if (ctx.getText().contains("right")) {
            type = "TurnRight";
        } else {
            type = "TurnLeft";
        }
        return new AcTurn(type, List.of(visitExpression(ctx.expression())));
    }

    @Override
    public ActionNode visitAcDecend(AeroScriptParser.AcDecendContext ctx) {
        //Node amount = visitExpression(ctx.expression());
        //System.out.println(amount);
        if (visitExpression(ctx.expression()) == null) {
            return new ActionNode("DescendToGround", List.of());
        }
        return new ActionNode("Descend", List.of(visitExpression(ctx.expression())));
    }

    @Override
    public ActionNode visitAcDock(AeroScriptParser.AcDockContext ctx) {
        return new ActionNode("Dock", List.of());
    }



    //oblig 1 interpreter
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
            return new PointNode(visitPoint(ctx.point()));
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
    public Point visitPoint(AeroScriptParser.PointContext ctx){
        Node left = visitExpression(ctx.expression(0));
        Node right = visitExpression(ctx.expression(1));
        return new Point(left.asNumber(left), right.asNumber(right));


    }


}
