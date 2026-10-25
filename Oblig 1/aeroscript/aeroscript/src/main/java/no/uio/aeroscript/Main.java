package no.uio.aeroscript;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.REPL;
import no.uio.aeroscript.type.Battery;

import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Battery battery = new Battery();
        Scanner userInput = new Scanner(System.in);


        String filePath = "src/main/resources/oblig 3/missioncontrol_2.aero";

        try {
            AeroScriptLexer lexer = new AeroScriptLexer (CharStreams.fromFileName(filePath));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            AeroScriptParser.ProgramContext programContext = parser.program();


            Interpreter interpreter = new Interpreter(battery);
            ProgramNode program = interpreter.visitProgram(programContext);
            program.validate();

            HashMap<String, Runnable> listener = new HashMap<>();
            REPL repl = new REPL(listener, program);
//            listener.put("launch", () -> {});

            System.out.println("Initiating REPL....\n");
            System.out.println("Write help for inputs.\n");
            System.out.println("\n");


//            userInput.hasNextLine()
            while(!repl.isTerminating()) {




                //READ
                System.out.println("\n Program read \n");

//                interpreter = new Interpreter(battery);
                program = interpreter.visitProgram(programContext);

                System.out.println("\n Program validate \n");

                program.validate();
                System.out.println(program);

                //System.out.println("AST: ");
                //System.out.println(program + "\n");
//
//
//                String u = userInput.nextLine();
//                if(u != ""){
//                    repl.command(u, u);
//                }

                //Evaluate
                System.out.println("\n Program Execute \n");
                program.execute(repl);
                System.out.println(program);

                //Print

                System.out.println("Input exit to quit:\n");
                if(userInput.nextLine().equalsIgnoreCase("exit")){
                    repl.command("exit", "exit");
                }
            }

            userInput.close();

        } catch (Exception e) {
            System.err.println("Error while parsing " + filePath);
            e.printStackTrace();
        }
    }
}