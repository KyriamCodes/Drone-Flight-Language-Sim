package no.uio.aeroscript;

import no.uio.aeroscript.typechecks.TypeChecker;
import no.uio.aeroscript.typechecks.TypeError;
import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.REPL;
import no.uio.aeroscript.type.Battery;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public class Main {
    public static void main(String[] args) {
        Battery battery = new Battery();
        String filePath = "src/main/resources/oblig 3/missioncontrol_2.aero";

        try {
            //creates all the variables we need to run the program
            AeroScriptLexer lexer = new AeroScriptLexer (CharStreams.fromFileName(filePath));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            AeroScriptParser.ProgramContext programContext = parser.program();

            Interpreter interpreter = new Interpreter(battery);
            ProgramNode program = interpreter.visitProgram(programContext);
            TypeChecker typeChecker = new TypeChecker(program);


            try{
                //typecheck the program to see if it is valid
                typeChecker.check();
            } catch (TypeError e) {
                System.err.println("\n-------------------------------------------" +
                        "-------------------------------------------" +
                        "\n  TypeError during type checking:\n  " +
                        e.getMessage() + "\n\n  TypeCheck Failed, Exiting Program! " + "\n" +
                        "-------------------------------------------" +
                        "-------------------------------------------\n");
                return;
            }

            //validate and confirm the program is ok to run
            program.validate();

            REPL repl = new REPL(program);

            System.out.println("Initiating REPL....\n");
            System.out.println("Write help for inputs.\n");
            System.out.println("\n");

            //runs the program
            program.execute(repl);


        }catch (Exception e) {
            System.err.println("Error while parsing " + filePath);
            e.printStackTrace();
        }
    }
}