package no.uio.aeroscript;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.stmt.Execution;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.REPL;
import no.uio.aeroscript.type.Battery;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public class Main {
    public static void main(String[] args) {
        /*
        idea:
        when writing something in the terminal, it will be sent to the interpreter to see if it corresponds to whatever
        we get in. like if its a message, we send the message in the interpreter to decode and see if the thing it sends
        in is a valid input.
        like if we write "obstacle", we do obstacle.
        if its message, we check if we have an ID message that

        WE READ ALL OF THE COMMANDS OF THE ACTION BEFORE WE RUN, SO THAT WHEN WE RUN WE HAVE A SEPARATE LIST FOR
        REACTIONS SO WE CAN CHECK THAT

        holdup gang wait i might be cooking
         */
        String filePath = "src/main/resources/program.aero";

        try {
            AeroScriptLexer lexer = new AeroScriptLexer (CharStreams.fromFileName(filePath));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            AeroScriptParser.ProgramContext programContext = parser.program();

            Interpreter interpreter = new Interpreter(new Battery());
            ProgramNode program = interpreter.visitProgram(programContext);
            program.validate();

            System.out.println("AST: ");
            System.out.println(program + "\n");

            Execution initialExecution = program.getInitialExecution();
            REPL repl = new REPL(null, null, initialExecution); // Må endres til å ta imot programNode

            program.execute();
        } catch (Exception e) {
            System.err.println("Error while parsing " + filePath);
            e.printStackTrace();
        }
    }
}