package no.uio.aeroscript;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Execution;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.REPL;
import no.uio.aeroscript.type.Battery;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.io.*;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
//        if (args.length < 1) {
//            System.out.println("Please specify the filename when running the program");
//
//            System.exit(1);
//        }

        //String filePath = args[0];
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

        /*
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {

                String expression = line.trim();

                if (expression.isEmpty()) {
                    continue;
                }

                System.out.println("Line:   " + line);

                try {
                    evaluateLine(expression);
                } catch (Exception e) {
                    System.err.println(
                            "Error while reading files: " + e.getMessage()
                    );
                }
            }
        } catch (IOException e) {
                System.err.println("error while reading: " + filePath);
            }
        }

        private static void evaluateLine(String input) {
            AeroScriptLexer lexer = new AeroScriptLexer(
                    CharStreams.fromString(input)
            );

            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);

            AeroScriptParser.ProgramContext programContext = parser.program();

            Interpreter interpreter = new Interpreter();
            //Node node = interpreter.visitProgram(programContext);
            ArrayList<Execution> executions = interpreter.visitProgram(programContext);

            //Object result = node.evaluate();

            for (Execution  execution: executions) {

                System.out.println("AST:    " + execution);
            }

            /*
            System.out.println("AST:    " + node);
            System.out.println("Result: " + result + "\n");
            */
    }
}