package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.expr.OperationNode;
import no.uio.aeroscript.ast.expr.PointNode;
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
    List<Execution> executions = new ArrayList<>();


    public Interpreter(Battery battery) {
        this.battery = battery;
    }


    @Override
    public ProgramNode visitProgram(AeroScriptParser.ProgramContext ctx) {

        for (AeroScriptParser.ExecutionContext executionContext : ctx.execution()) {
            Execution execution = visitExecution(executionContext);
            executions.add(execution);
        }

        return new ProgramNode(executions);
    }

    @Override
    public Execution visitExecution(AeroScriptParser.ExecutionContext ctx) {
        String id = ctx.ID(0).getText();
        String nextId = ctx.ID().size() > 1 ? ctx.ID(1).getText() : null;


        boolean start = ctx.getChild(0).getText().equals("->");

        Execution exec = new Execution(battery, id, nextId, start);
        for (AeroScriptParser.StatementContext statementContext : ctx.statement()) {
            Statement statement = visitStatement(statementContext);
            exec.addStatement(statement);
        }

        return exec;
    }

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

    @Override
    public Statement visitReaction(AeroScriptParser.ReactionContext ctx) {
        String[] ctxString = ctx.getText().split("->");
        String nextID = ctxString[1];
        Scanner userInput = new Scanner(System.in);

        if (ctx.getText().contains("lowbattery")) {
            if(battery.getBatteryLevel() < 20) {
                Event event = new Event(EventType.LOW_BATTERY, null);

                return new Reaction(battery, event, nextID);
            }
        }


        if (ctx.getText().contains("obstacle")) {
            System.out.print("Input obstacle you run into: " );
            String obstacle = "tree";
                    //userInput.nextLine();

            if(!obstacle.equalsIgnoreCase("")) {
                Event event = new Event(EventType.OBSTACLE, null);

                userInput.close();
                return new Reaction(battery, event, nextID);
            }
        }


        if (ctx.getText().contains("message")) {
            System.out.print("Input: " + ctxString[0] + " " + ctxString[1]);
            String message = userInput.nextLine();

            if(!message.equalsIgnoreCase("")) {
                Event event = new Event(EventType.MESSAGE, message);

                userInput.close();
                return new Reaction(battery, event, nextID);
            }
        }

        return null;

        //move the code below over to the catch-block?
//        throw new IllegalArgumentException("\nFound no matching reactionCTX.\n" +
//                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
//                ctx.getText() + "\nError in: 'Interpreter.java'  visitReaction()\n");
    }

    @Override
    public Statement visitEvent(AeroScriptParser.EventContext ctx){
        //how I understand it: we visit the statement and checks if it contains a "on x", and save the ctx for later use

        if(Objects.equals(ctx.getText(), "obstacle")){
            //reactionList.put(EventType.OBSTACLE, null);
            //TODO visits event obstacle
            System.out.print("Obstacle encountered");
        }

        if(Objects.equals(ctx.getText(), "low battery")){
            //reactionList.put(EventType.LOW_BATTERY, null);
            //TODO visits event low battery
            System.out.print("low battery encountered");

        }

        if(ctx.getText().contains("message")){
            //reactionList.put(EventType.MESSAGE, null);
            //TODO visits event message
            System.out.print("message encountered");

            //calls setMessageKeyword
        }


        throw new IllegalArgumentException("\nFound no matching eventCTX.\n" +
                "CTX: " + ctx + "\nIN TEXT FORMAT: " +
                ctx.getText() + "\nError in: 'Interpreter.java'  visitEvent()\n");
    }


    //Actions:
    @Override
    public Statement visitAction(AeroScriptParser.ActionContext ctx) {
        if (ctx != null) {
            if (ctx.time != null) {
                time = visitExpression(ctx.time);
            }
            if (ctx.speed != null) {
                speed = visitExpression(ctx.speed);
            }

            if (ctx.acDock() != null) {
                return visitAcDock(ctx.acDock());

            } else if (ctx.acMove() != null) {
                if (ctx.acMove().point() != null) {
                    //THisones for point:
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
        return new AcTurn(battery, ctx.getText(), visitExpression(ctx.expression()));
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
    public PointNode visitPoint(AeroScriptParser.PointContext ctx) {
        Node left = visitExpression(ctx.expression(0));
        Node right = visitExpression(ctx.expression(1));
        return new PointNode(left, right);


    }
}
