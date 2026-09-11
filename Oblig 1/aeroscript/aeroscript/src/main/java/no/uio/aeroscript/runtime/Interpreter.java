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

        if (ctx == null){
            throw new IllegalArgumentException("Ctx is null; Expected a valid argument but got null.");
        }


        if (ctx.RANDOM() != null) {

            //For no range provided into random
            if (ctx.expression().isEmpty()) {
                return new OperationNode("RANDOM");
            }

            //For 1 bound provided into random
            if (ctx.expression().size() == 1) {
                return new OperationNode("RANDOM",
                        visitExpression(ctx.expression(0)));
            }

            //For 2 bounds provided into random
            if (ctx.expression().size() == 2) {
                return new OperationNode("RANDOM",
                        visitExpression(ctx.expression(0)),
                        visitExpression(ctx.expression(1)));
            }
        }

        if (ctx.NEG() != null){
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


        if (ctx.POINT() != null) {
            return new OperationNode("POINT",
                    visitExpression(ctx.expression(0)),
                    visitExpression(ctx.expression(1)));
        }

        if (ctx.NUMBER() != null) {
            return new NumberNode(Float.parseFloat(ctx.NUMBER().getText()));
        }

        //if we get an argument that is not valid
        throw new IllegalArgumentException("Found no matching expression.\n" +
                "Error in: 'Interpreter.java'");
    }

    @Override
    public Object visitOp(AeroScriptParser.OpContext ctx){
        if(ctx.PLUS() != null){return "PLUS";}
        if(ctx.MINUS() != null){return "MINUS";}
        if(ctx.TIMES() != null){return "TIMES";}

        //if we get an operator that is not valid
        throw new IllegalArgumentException("Found no matching operator.\n" +
                "Error in: 'Interpreter.java'");
    }
}
