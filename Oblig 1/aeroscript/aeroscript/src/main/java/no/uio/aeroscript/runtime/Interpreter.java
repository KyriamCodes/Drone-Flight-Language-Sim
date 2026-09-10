package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.expr.OperationNode;

public class Interpreter extends AeroScriptBaseVisitor<Object> {

    @Override
    public Node visitProgram(AeroScriptParser.ProgramContext ctx){
        AeroScriptParser.ExpressionContext expr = ctx.expression(0);
        return visitExpression(expr);
    }

    @Override
    public Node visitExpression(AeroScriptParser.ExpressionContext ctx) {

        if (ctx.NEG() != null){
            return new OperationNode("NEG",
                    visitExpression(ctx.expression(0)));
        }

        //For operations:
        if (ctx.op() != null) {
            Node left = visitExpression(ctx.expression(0));
            Node right = visitExpression(ctx.expression(1));
            return new OperationNode((String) visitOp(ctx.op()), left, right);
        }


        if (ctx.LPAREN() != null) {
            visitExpression(ctx.expression(0));
        }

        if (ctx.POINT() != null) {
            return new OperationNode("POINT",
                    visitExpression(ctx.expression(0)),
                    visitExpression(ctx.expression(1)));
        }

        if (ctx.RANDOM() != null) {
            return new OperationNode("RANDOM",
                    visitExpression(ctx.expression(0)),
                    visitExpression(ctx.expression(1)));
        }

        if (ctx.NUMBER() != null) {
            return new NumberNode(Float.parseFloat(ctx.NUMBER().getText()));
        }



        //If expressions fits nothing.
        System.out.println("Found no matching expression.\n" +
                "Error in: 'Interpreter.java'");
        return null;
    }

    @Override
    public Object visitOp(AeroScriptParser.OpContext ctx){
        if(ctx.PLUS() != null){return "PLUS";}
        if(ctx.MINUS() != null){return "MINUS";}
        if(ctx.TIMES() != null){return "TIMES";}

        //if we get another argument that is not valid
        throw new IllegalArgumentException("Argument not valid");
    }


    //Separate tree for printing (to make it easier). Might integrate into one tree later
    public String visitProgramString(AeroScriptParser.ProgramContext ctx){
        AeroScriptParser.ExpressionContext expr = ctx.expression(0);        //gets the first element of the list
        return visitExpressionString(expr);
    }

    public String visitExpressionString(AeroScriptParser.ExpressionContext ctx) {
        if (ctx.NEG() != null){
            return "neg" +
                    visitExpressionString(ctx.expression(0));
        }

        //For operations:
        if (ctx.op() != null) {
            return visitExpressionString(ctx.expression(0)) +
                    visitOpString(ctx.op()) +
                    visitExpressionString(ctx.expression(1));
        }

        if (ctx.LPAREN() != null) {
            return "( " +visitExpressionString(ctx.expression(0)) + " )";
        }

        if (ctx.POINT() != null) {
            return ("POINT (" +
                    visitExpressionString(ctx.expression(0)) + ", " +
                    visitExpressionString(ctx.expression(1)) + ")");
        }

        if (ctx.RANDOM() != null) {
            return ("RANDOM [" +
                    visitExpressionString(ctx.expression(0)) + ", " +
                    visitExpressionString(ctx.expression(1)) + "]");
        }

        if (ctx.NUMBER() != null) {
            return ctx.NUMBER().toString();
        }


        //If expressions fits nothing.
        System.out.println("Found no matching expression.\n" +
                "Error in: 'Interpreter.java'");
        return null;
    }

    public Object visitOpString(AeroScriptParser.OpContext ctx){
        if(ctx.PLUS() != null){return "+";}
        if(ctx.MINUS() != null){return "-";}
        if(ctx.TIMES() != null){return "*";}

        //if we get another argument that is not valid
        throw new IllegalArgumentException("Argument not valid");
    }


    public String prettyPrint(AeroScriptParser.ProgramContext ctx) {
        return visitProgramString(ctx);
    }
}
