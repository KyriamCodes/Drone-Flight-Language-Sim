package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.expr.*;
import no.uio.aeroscript.ast.stmt.Execution;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.ast.stmt.Reaction;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.ast.stmt.actions.*;
import no.uio.aeroscript.type.Battery;

import java.util.*;

public class Interpreter extends AeroScriptBaseVisitor<Object> {
    Battery battery;
    Node time = null;
    Node speed = null;

    public Interpreter(Battery battery) {
        this.battery = battery;
    }


    @Override
    public ProgramNode visitProgram(AeroScriptParser.ProgramContext ctx) {
        List<Execution> executions = new ArrayList<>();

        //goes through the list of executions in the ctx to run each statement
        for (AeroScriptParser.ExecutionContext executionContext : ctx.execution()) {
            Execution execution = visitExecution(executionContext);
            executions.add(execution);
        }

        //sends the table of executions to programNode
        return new ProgramNode(executions);
    }

    @Override
    public Execution visitExecution(AeroScriptParser.ExecutionContext ctx) {
        String id = ctx.ID(0).getText();
        String nextId = ctx.ID().size() > 1 ? ctx.ID(1).getText() : null;

        //Checks if the execution is called upon by the script.
        boolean start = ctx.getChild(0).getText().equals("->");

        Execution exec = new Execution(battery, id, nextId, start);
        for (AeroScriptParser.StatementContext statementContext : ctx.statement()) {
            Statement statement = visitStatement(statementContext);
            exec.addStatement(statement);
        }

        return exec;
    }

    //checks if we are working with an action or a reaction
    @Override
    public Statement visitStatement(AeroScriptParser.StatementContext ctx) {
        if (ctx.reaction() != null) {
            return visitReaction(ctx.reaction());
        }

        if (ctx.action() != null) {
            return visitAction(ctx.action());
        }

        throw new IllegalArgumentException("\nFound no matching statementCTX.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java'  visitStatement()\n");
    }

    //checks what kind of reaction we are working with
    @Override
    public Statement visitReaction(AeroScriptParser.ReactionContext ctx) {
        String nextID = ctx.ID().getText();
        AeroScriptParser.EventContext eventCtx = ctx.event();
        Event event;

        //removes the space and checks if it says low battery
        if (eventCtx.getText().replaceAll("\\s+", "").equals("lowbattery")) {
            event = new Event(EventType.LOW_BATTERY, null);
        } else if (eventCtx.getText().contains("obstacle")) {
            event = new Event(EventType.OBSTACLE, null);
        } else if (eventCtx.getText().contains("message") && eventCtx.ID() != null) {
            String message = eventCtx.ID().getText();
            event = new Event(EventType.MESSAGE, message);
        }
        else {

            throw new IllegalArgumentException("\nFound no matching reactionCTX.\n" +
                    "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                    ctx.getText() + "\nError in: 'Interpreter.java'  visitReaction()\n");
        }
        return new Reaction(battery, event, nextID);
    }


    //Actions:
    @Override
    public Statement visitAction(AeroScriptParser.ActionContext ctx) {
        if (ctx != null) {
            //resets the time /speed values, so that they don't bleed over
            if (ctx.time != null) {
                time = visitExpression(ctx.time);
            } else {
                time = null;
            }

            if (ctx.speed != null) {
                speed = visitExpression(ctx.speed);
            } else {
                speed = null;
            }

            //checks which action it triggers
            if (ctx.acDock() != null) {
                return visitAcDock(ctx.acDock());

            } else if (ctx.acMove() != null) {
                if (ctx.acMove().point() != null) {
                    //This ones for point:
                    return visitAcMove(ctx.acMove());

                } else if (ctx.acMove().expression() != null) {
                    //This one for meter
                    return visitAcMove(ctx.acMove());

                }

            } else if (ctx.acTurn() != null) {
                return visitAcTurn(ctx.acTurn());

            } else if (ctx.acAscend() != null) {
                return visitAcAscend(ctx.acAscend());

            } else if (ctx.acDecend() != null) {
                return visitAcDecend(ctx.acDecend());
            }
        }

        throw new IllegalArgumentException("\nFound no matching actionCTX.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java'  visitAction()\n");
    }


    //action statements:
    @Override
    public Statement visitAcAscend(AeroScriptParser.AcAscendContext ctx) {
        return new AcAscend(battery, visitExpression(ctx.expression()), time, speed);
    }


    @Override
    public Statement visitAcMove(AeroScriptParser.AcMoveContext ctx) {
        if (ctx.point() != null) {
            return new AcMovePoint(battery, visitPoint(ctx.point()), time, speed);
        }

        return new AcMoveDistance(battery, visitExpression(ctx.expression()), time, speed);
    }


    @Override
    public Statement visitAcTurn(AeroScriptParser.AcTurnContext ctx) {
        return new AcTurn(battery, visitExpression(ctx.expression()),  ctx.getText(), time, speed);
    }

    @Override
    public Statement visitAcDecend(AeroScriptParser.AcDecendContext ctx) {
        if (ctx.expression() == null) {
            return new AcDescendGround(battery, time, speed);
        }
        return new AcDescendAir(battery, visitExpression(ctx.expression()), time, speed);
    }

    @Override
    public Statement visitAcDock(AeroScriptParser.AcDockContext ctx) {
        return new AcDock(battery, time, speed);
    }


    //Expressions:
    @Override
    public Node visitExpression(AeroScriptParser.ExpressionContext ctx) {
        //checks which expression the ctx triggers for
        if (ctx.RANDOM() != null) {
            return (Node) visitRange(ctx.range());
        }

        if (ctx.NEG() != null) {
            return new OperationNode("NEG",
                    visitExpression(ctx.expression(0)));
        }

        //For operations:
        if (ctx.op() != null) {
            Node left = visitExpression(ctx.expression(0));
            Node right = visitExpression(ctx.expression(1));

            return new OperationNode(((String) visitOp(ctx.op())), left, right);
        }   //turns the operator into a string and sends that into operation node


        if (ctx.LPAREN() != null) {
            return visitExpression(ctx.expression(0));
        }


        if (ctx.point() != null) {
            return visitPoint(ctx.point());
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
    public Object visitOp(AeroScriptParser.OpContext ctx) {
        if (ctx.PLUS() != null) {
            return "PLUS";
        }
        if (ctx.MINUS() != null) {
            return "MINUS";
        }
        if (ctx.TIMES() != null) {
            return "TIMES";
        }
        if (ctx.DIVIDE() != null) {
            return "DIVIDE";
        }
        if (ctx.MODULO() != null) {
            return "MODULO";
        }

        //if we get an operator that is not valid
        throw new IllegalArgumentException("\nFound no matching expression.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java  visitOP()'\n");
    }

    @Override
    public Object visitRange(AeroScriptParser.RangeContext ctx) {
        //For no range provided into random
        if (ctx == null) {
            return new RangeNode();
        }

        //For 1 bound provided into random
        if (ctx.expression().size() == 1) {
            return new RangeNode(
                    visitExpression(ctx.expression(0)));
        }

        //For 2 bounds provided into random
        if (ctx.expression().size() == 2) {
            return new RangeNode(
                    visitExpression(ctx.expression(0)),
                    visitExpression(ctx.expression(1)));
        }

        throw new IllegalArgumentException("\nFound no matching expression.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java  visitRange()'\n");
    }

    @Override
    public PointNode visitPoint(AeroScriptParser.PointContext ctx) {
        Node left = visitExpression(ctx.expression(0));
        Node right = visitExpression(ctx.expression(1));
        return new PointNode(left, right);


    }
}
