package no.uio.aeroscript.typechecks;

import no.uio.aeroscript.ast.expr.*;
import no.uio.aeroscript.ast.stmt.actions.*;
import no.uio.aeroscript.type.Battery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TypecheckTest {
    Battery battery = new Battery();

    @BeforeEach
    void setUp() {
        battery = new Battery();
    }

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


    @Test
    void ascendTypecheckError() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcAscend ascend = new AcAscend(battery, point, null, null);

        assertThrows(TypeError.class, () ->
                ascend.typeCheck()
        );
    }

    @Test
    void ascendTypecheckErrorSpeed() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcAscend ascend = new AcAscend(battery, left, right,point);

        assertThrows(TypeError.class, () ->
                ascend.typeCheck()
        );
    }

    @Test
    void ascendTypecheckErrorTime() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcAscend ascend = new AcAscend(battery, left, point, right);

        assertThrows(TypeError.class, () ->
                ascend.typeCheck()
        );
    }

    @Test
    void descendAirTypecheckError() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcDescendAir action = new AcDescendAir(battery, point, null, null);

        assertThrows(TypeError.class, () ->
                action.typeCheck()
        );
    }

    @Test
    void descendGroundTypecheckError() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcDescendGround action = new AcDescendGround(battery, point, point);

        assertThrows(TypeError.class, () ->
                action.typeCheck()
        );
    }


    @Test
    void dockTypecheckError() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcDock action = new AcDock(battery, point, point);

        assertThrows(TypeError.class, () ->
                action.typeCheck()
        );
    }

    @Test
    void moveDistanceTypecheckError() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcMoveDistance action = new AcMoveDistance(battery, point, point, point );

        assertThrows(TypeError.class, () ->
                action.typeCheck()
        );
    }

    @Test
    void turnDistanceTypecheckError() {
        NumberNode left = new NumberNode(8f);
        NumberNode right = new NumberNode(42f);

        PointNode point = new PointNode(left, right);

        AcTurn action = new AcTurn(battery, point, "left", point, point );

        assertThrows(TypeError.class, () ->
                action.typeCheck()
        );
    }


}
