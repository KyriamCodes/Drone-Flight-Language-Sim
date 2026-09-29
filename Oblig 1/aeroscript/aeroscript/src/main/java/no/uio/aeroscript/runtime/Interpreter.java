package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.expr.*;


public class Interpreter extends AeroScriptBaseVisitor<Object> {

    @Override
    public Node visitProgram(AeroScriptParser.ProgramContext ctx){
        AeroScriptParser.ExpressionContext expr = ctx.expression(0);
        return visitExpression(expr);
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
