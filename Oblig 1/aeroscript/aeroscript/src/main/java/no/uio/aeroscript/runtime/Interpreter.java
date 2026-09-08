package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.expr.OperationNode;

public class Interpreter extends AeroScriptBaseVisitor<Object> {

    @Override
    public Node visitProgram(AeroScriptParser.ProgramContext ctx){
        AeroScriptParser.ExpressionContext expr = ctx.expr();
        return visit(expr);
    }

    @Override
    public Node visitExpression(AeroScriptParser.ExpressionContext ctx) {

        //for operasjoner:

        //For interpreting PLUS from grammar
        if (ctx.op().PLUS().toString() != null) {
            Node left = visitExpression(ctx.expression(0));
            Node right = visitExpression(ctx.expression(1));
            return new OperationNode("PLUS", left, right);
        }

        //For interpreting MINUS from grammar
        if (ctx.op().MINUS().toString() != null) {
            Node left = visitExpression(ctx.expression(0));
            Node right = visitExpression(ctx.expression(1));
            return new OperationNode("MINUS", left, right);
        }

        //For interpreting TIMES from grammar
        if (ctx.op().TIMES().toString() != null) {
            Node left = visitExpression(ctx.expression(0));
            Node right = visitExpression(ctx.expression(1));
            return new OperationNode("TIMES", left, right);
        }

        if (ctx.LPAREN() != null) {
            visitExpression(ctx.expression(0));
        }

        if (ctx.POINT() != null) {
            //
        }

        if (ctx.RANDOM() != null) {
            //
        }

        if (ctx.NUMBER() != null) {
            return new NumberNode(ctx.NUMBER());
        }

        //If expressions fits nothing.
        System.out.println("Found no matching expression.\n" +
                "Error in: 'Interpreter.java'");
        return null;
    }
}
