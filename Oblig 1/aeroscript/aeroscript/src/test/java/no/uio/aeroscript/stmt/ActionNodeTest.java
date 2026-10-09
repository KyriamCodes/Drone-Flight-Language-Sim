//package no.uio.aeroscript.stmt;
//
//import no.uio.aeroscript.ast.stmt.ActionNode;
//import no.uio.aeroscript.type.Point;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//
//public class ActionNodeTest {
//    protected ActionNode ac;
//
//
//    @BeforeEach
//    void setup(){ ac = new ActionNode();}
//
//
//    @Test
//    void moveWithPoint(){
//        ac.acMovePoint(new Point(10,10));
//        assertEquals(10, ac.getX());
//        assertEquals(10, ac.getY());
//
//
//
//        assertEquals(Math.round(Math.sqrt(200)), Math.round(ac.getBattery().getTravelledDistance()));
//        assertEquals(100 - (Math.round(Math.sqrt(200))*0.5), Math.round(ac.getBattery().getBatteryLevel()));
//    }
//
//    @Test
//    void moveWithPointWithNegativeValues(){
//        ac.acMovePoint(new Point(-5,-8));
//        assertEquals(-5, ac.getX());
//        assertEquals(-8, ac.getY());
//
//
//
//        assertEquals(Math.round(Math.sqrt(89)), Math.round(ac.getBattery().getTravelledDistance()));
//        assertEquals(95, Math.round(ac.getBattery().getBatteryLevel()));
//    }
//
//    @Test
//    void moveWithNumbers(){
//        ac.acMoveMeter("X",5);
//        ac.acMoveMeter("Y",3*4);
//
//        assertEquals(5, ac.getX());
//        assertEquals(12, ac.getY());
//        assertEquals(91.5 , ac.getBattery().getBatteryLevel());
//    }
//
//    @Test
//    void moveWithNegativeNumbers(){
//        ac.acMoveMeter("X",-2);
//        ac.acMoveMeter("Y",3-5);
//
//        assertEquals(-2, ac.getX());
//        assertEquals(-2, ac.getY());
//        assertEquals(98, ac.getBattery().getBatteryLevel());
//    }
//
//
//
//
//
//}
