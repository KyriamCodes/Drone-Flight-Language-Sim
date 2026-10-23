package no.uio.aeroscript;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.stmt.Execution;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.REPL;
import no.uio.aeroscript.type.Battery;

import java.util.HashMap;
import java.util.Scanner;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public class Main {
    public static void main(String[] args) {

        String filePath = "src/main/resources/oblig 3/missioncontrol_2.aero";

        try {
            AeroScriptLexer lexer = new AeroScriptLexer (CharStreams.fromFileName(filePath));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            AeroScriptParser.ProgramContext programContext = parser.program();

            Scanner userInput = new Scanner(System.in);
            Interpreter interpreter = new Interpreter(new Battery(), userInput);
            ProgramNode program = interpreter.visitProgram(programContext);
            program.validate();

            System.out.println("AST: ");
            System.out.println(program + "\n");

            // Ignorer mye av dette siden det er ikke sånn det skal kjøres og se ut 
            // Dette er mesteparten bare for å teste REPL
            HashMap<String, Runnable> listener = new HashMap<String, Runnable>();
            listener.put("launch", () -> {});
            Execution initialExecution = program.getInitialExecution();
            REPL repl = new REPL(program, listener, initialExecution); 
            repl.command("message", "launch");

            program.execute();
            userInput.close();
        } catch (Exception e) {
            System.err.println("Error while parsing " + filePath);
            e.printStackTrace();
        }
    }
}