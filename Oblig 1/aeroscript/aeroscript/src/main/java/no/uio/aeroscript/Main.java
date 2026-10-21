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