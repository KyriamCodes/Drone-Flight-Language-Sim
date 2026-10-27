package no.uio.aeroscript.ast.stmt.actions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.expr.PointNode;
import no.uio.aeroscript.type.Battery;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ActionsTest {
    protected Battery battery = new Battery();
    protected Node distance;
    protected Node time;
    protected Node speed;
    protected Node left;
    protected Node right;
    protected PointNode point;
    protected String direction;
    protected Node angle;

    @BeforeEach
    void setUp() {
        battery = new Battery();
        distance = new NumberNode((float) 20);
        time = new NumberNode((float) 10);
        speed = new NumberNode((float) 10);
        left = new NumberNode((float) 10);
        right = new NumberNode((float) 10);
        point = new PointNode(left, right);
        direction = "left";
        angle = new NumberNode((float) 180);
    }
    
    @Test
    void testAcAscend() {
        AcAscend action = new AcAscend(battery, distance, null, null);
        assertDoesNotThrow(action::execute);

        action = new AcAscend(battery, distance, time, speed);
        assertDoesNotThrow(action::execute);

        //distance = new NumberNode((float) -10);
        //time = new NumberNode((float) 0);
        //time = new NumberNode((float) 0);
        action = new AcAscend(battery, null, null, null);
        assertThrows(NullPointerException.class, action::execute);
    }

    @Test
    void testAcDescend() {
        AcDescendAir action = new AcDescendAir(battery, distance, null, null);
        assertDoesNotThrow(action::execute);

        action = new AcDescendAir(battery, distance, time, speed);
        assertDoesNotThrow(action::execute);

        action = new AcDescendAir(battery, null, null, null);
        assertThrows(NullPointerException.class, action::execute);
    }

    @Test
    void testAcDescendToGround() {
        AcDescendGround action = new AcDescendGround(battery, null, null);
        assertDoesNotThrow(action::execute);

        action = new AcDescendGround(battery, time, speed);
        assertDoesNotThrow(action::execute);
    }

    @Test
    void testAcDock() {
        AcDock action = new AcDock(battery, null, null);
        assertDoesNotThrow(action::execute);

        action = new AcDock(battery, time, speed);
        assertDoesNotThrow(action::execute);
    }

    @Test
    void testAcMoveDistance() {
        AcMoveDistance action = new AcMoveDistance(battery, distance, null, null);
        assertDoesNotThrow(action::execute);

        action = new AcMoveDistance(battery, distance, time, speed);
        assertDoesNotThrow(action::execute);

        action = new AcMoveDistance(battery, null, null, null);
        assertThrows(NullPointerException.class, action::execute);
    }

    @Test
    void testMovePoint() {
        AcMovePoint action = new AcMovePoint(battery, point, null, null);
        assertDoesNotThrow(action::execute);

        action = new AcMovePoint(battery, point, time, speed);
        assertDoesNotThrow(action::execute);

        action = new AcMovePoint(battery, null, null, null);
        assertThrows(NullPointerException.class, action::execute);
    }

    @Test
    void testAcTurn() {
        AcTurn action = new AcTurn(battery, direction, angle);
        assertDoesNotThrow(action::execute);

        angle = new NumberNode((float) 30);
        direction = "right";
        float time = 10;
        float speed = 10;
        action = new AcTurn(battery, direction, angle, time, speed);
        assertDoesNotThrow(action::execute);

        assertThrows(NullPointerException.class, () ->
            new AcTurn(battery, null, null, null, null)
        );      
    }
}
