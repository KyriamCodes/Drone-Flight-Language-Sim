package no.uio.aeroscript.runtime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
//import java.util.List;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
//import no.uio.aeroscript.ast.event.Event;
//import no.uio.aeroscript.ast.event.EventType;
//import no.uio.aeroscript.ast.stmt.Execution;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.type.Battery;

    /*
    protected Battery battery = new Battery();
    protected Execution execution = new Execution(battery, "SpecialTour", "TakeOff", true);
    protected Execution execution_2 = new Execution(battery, "TakeOff", "GoHome", false);
    protected Execution execution_3 = new Execution(battery, "GoHome", null, false);
    protected ProgramNode program = new ProgramNode(List.of(execution, execution_2, execution_3)); 
    protected REPL repl = new REPL(program);
    */

public class REPLTest {
    protected Battery battery;
    protected ProgramNode program;
    protected REPL repl;
    protected final String filePath = "src/main/resources/oblig 3/testScript.aero";

    @BeforeEach
    void setUp() throws Exception {
        battery = new Battery();

        AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromPath(Path.of(filePath)));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        AeroScriptParser parser = new AeroScriptParser(tokens);
        AeroScriptParser.ProgramContext programContext = parser.program();

        Interpreter interpreter = new Interpreter(battery);
        program = interpreter.visitProgram(programContext);

        repl = new REPL(program);
    }


    @Test
    void testTerminate() {
        assertFalse(repl.isTerminating());

        repl.terminate();
        assertTrue(repl.isTerminating());
    }

    @Test
    void testCommand() {
        assertFalse(repl.command("unknown", ""));

        assertFalse(repl.command("help", "help"));

        assertTrue(repl.command("info", "info"));

        assertTrue(repl.command("message", "start"));

        assertTrue(repl.command("lowbattery", "lowbattery"));

        assertTrue(repl.command("obstacle", "obstacle"));

        assertTrue(repl.command("exit", "exit"));
    }
}