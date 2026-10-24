package no.uio.aeroscript;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.ast.stmt.Execution;
import no.uio.aeroscript.ast.stmt.ProgramNode;
import no.uio.aeroscript.runtime.Interpreter;
import no.uio.aeroscript.runtime.REPL;
import no.uio.aeroscript.type.Battery;

import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Battery battery = new Battery();
        Scanner userInput = new Scanner(System.in);


        while(battery.getRequestStatus()){
            System.out.println("");
        }

        String filePath = "src/main/resources/oblig 3/randomtour.aero";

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
            listener.put("launch", () -> {});


            while(!repl.isTerminating() && !Objects.equals(userInput.nextLine(), "exit")) {
                if(userInput.nextLine().equalsIgnoreCase("exit")){
                    repl.command("exit", "exit");
                }

                interpreter = new Interpreter(battery);
                program = interpreter.visitProgram(programContext);
                program.validate();

                //System.out.println("AST: ");
                //System.out.println(program + "\n");

                repl.command("","");
                program.execute();
            }

            userInput.close();

        } catch (Exception e) {
            System.err.println("Error while parsing " + filePath);
            e.printStackTrace();
        }
    }
}