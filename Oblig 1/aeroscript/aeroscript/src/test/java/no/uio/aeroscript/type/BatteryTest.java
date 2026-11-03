//package no.uio.aeroscript.type;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//class BatteryTest {
//    protected Battery battery = new Battery();
//
//    @BeforeEach
//    void setUp() {
//        battery = new Battery();    //resets the battery with new values for each test
//    }
//
//    @Test
//    void newBatteryStartsFullyCharged() {
//        assertEquals(100, battery.getBatteryLevel());
//        assertEquals(0, battery.getAltitude());
//        assertEquals(0, battery.getTravelledDistance());
//    }
//
//    @Test
//    void evaluateDepleteUsage() {
//        battery.depleteBattery(10);
//        assertEquals(90, battery.getBatteryLevel());
//    }
//
//    @Test
//    void negativeBatteryLevel() {
//        battery.setBatteryLevel(10);
//
//        assertThrows(IndexOutOfBoundsException.class, () ->
//                battery.depleteBattery(20)
//        );
//    }
//
//
//    @Test
//    void setBatteryLevelOOB() {
//        assertThrows(IndexOutOfBoundsException.class, () ->
//                battery.setBatteryLevel(101));
//    }
//
//    @Test
//    void moveTest() {
//        battery.moveUsage(10, 0, 0);
//
//        assertEquals(95, battery.getBatteryLevel());
//        assertEquals(10, battery.getTravelledDistance());
//    }
//
//    @Test
//    void moveWithArguments() {
//        battery.moveUsage(10, 10, 10);
//
//        assertEquals(84, battery.getBatteryLevel());
//        assertEquals(10, battery.getTravelledDistance());
//    }
//
//    @Test
//    void turnUsageReducesBatteryLevel() {
//        battery.turnUsage(10, 0, 0);
//
//        assertEquals(97, battery.getBatteryLevel());
//    }
//
//    @Test
//    void ascendCheckVariables() {
//        battery.ascendUsage(10, 0, 0);
//
//        assertEquals(10, battery.getAltitude());
//        assertEquals(10, battery.getTravelledDistance());
//    }
//
//    @Test
//    void checkDescending() {
//        battery.ascendUsage(100, 0, 0);
//        battery.descendInAir(10, 0, 0);
//
//        assertEquals(90, battery.getAltitude());
//
//        battery.descendToGround(0, 0);
//        assertEquals(0, battery.getAltitude());
//        assertEquals(200, battery.getTravelledDistance());
//    }
//
//    @Test
//    void descendNegativeDistance() {
//        battery.ascendUsage(10, 0, 0);
//        battery.descendInAir(20, 0, 0);
//
//        assertEquals(-10, battery.getAltitude());
//        assertEquals(30, battery.getTravelledDistance());
//    }
//}