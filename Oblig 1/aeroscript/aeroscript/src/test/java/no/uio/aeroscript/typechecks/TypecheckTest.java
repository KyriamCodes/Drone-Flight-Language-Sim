package no.uio.aeroscript.typechecks;

import no.uio.aeroscript.Typechecks.Type;
import no.uio.aeroscript.ast.expr.*;
import no.uio.aeroscript.type.Point;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TypecheckTest {

    //tests to see if the different classes return the right type
    @Test
    void numberNodeType() {
        NumberNode numberNode = new NumberNode(42f);

        assertEquals(Type.NUM, numberNode.typeCheck());
    }

    @Test
    void operationNodeType() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        OperationNode operationNode = new OperationNode("+", left, right);

        assertEquals(Type.NUM, operationNode.typeCheck());
    }

    @Test
    void pointNodeType() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);
        PointNode point = new PointNode(left, right);

        assertEquals(Type.POINT, point.typeCheck());
    }

    @Test
    void rangeNodeType() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);
        RangeNode range = new RangeNode(left, right);

        assertEquals(Type.RANGE, range.typeCheck());
    }
}
