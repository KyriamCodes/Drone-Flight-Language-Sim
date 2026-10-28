package no.uio.aeroscript.ast.stmt;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.type.Battery;

public class ProgramNodeTest {
    protected Battery battery = new Battery();
    protected Execution execution = new Execution(battery, "SpecialTour", "TakeOff", true);
    protected Execution execution_2 = new Execution(battery, "TakeOff", "GoHome", false);
    protected Execution execution_3 = new Execution(battery, "GoHome", null, false);
    protected ProgramNode program = new ProgramNode(List.of(execution, execution_2, execution_3)); 

    @Test
    void testValidate() {
        assertDoesNotThrow(() -> program.validate());

        execution = new Execution(battery, "SpecialTour", "Spin", true);
        program = new ProgramNode(List.of(execution, execution_2, execution_3)); 
        assertThrows(IllegalStateException.class, () -> program.validate());
    }

    @Test
    void testStartExecution() {
        assertDoesNotThrow(() -> program.startExecution());

        program = new ProgramNode(List.of()); 
        assertThrows(IllegalStateException.class, () -> program.startExecution());
    }

    @Test
    void testDispatch() {
        Event event = new Event(EventType.LOW_BATTERY, "lowbattery");
        assertFalse(program.dispatch(event));
    }
}
