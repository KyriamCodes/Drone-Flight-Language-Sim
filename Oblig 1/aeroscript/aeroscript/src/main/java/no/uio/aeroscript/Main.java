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

        ReentrantLock lock = new ReentrantLock();
        //interpreter thread:
        Thread iThread = new Thread();

        //REPL thread:
        Thread rThread = new Thread();

        //this should all be trapped in the while loop to keep repl running

        while(battery.getRequestStatus()){
            //during each switch here to make sure no concurrency issues happen,
            //each thread should lock and unlock the relevant battery methods before
            //and after using them, respectivly.
            //after use they should aslso use the relaterd clear methods in battery

            //interpreter thread should send out reaction event string
            //Replthread should then read event string and ask user for relevant command
            //interpreter should read in user input through battery
            //after user gives input repl should update requeststatus to allow interpreter to move on
            //and this loop to break.
            System.out.println("");
        }

        String filePath = "src/main/resources/oblig 3/missioncontrol_2.aero";

        try {
            AeroScriptLexer lexer = new AeroScriptLexer (CharStreams.fromFileName(filePath));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            AeroScriptParser.ProgramContext programContext = parser.program();

//            Scanner userInput = new Scanner(System.in);
//            Battery battery = new Battery();

            Interpreter interpreter = new Interpreter(battery);
            ProgramNode program = interpreter.visitProgram(programContext);
            program.validate();



            // Ignorer mye av dette siden det er ikke sånn det skal kjøres og se ut 
            // Dette er mesteparten bare for å teste REPL
            HashMap<String, Runnable> listener = new HashMap<String, Runnable>();

            listener.put("launch", () -> {});
            Execution initialExecution = program.getInitialExecution();
            REPL repl = new REPL(listener, initialExecution);


            while(!repl.isTerminating() && !Objects.equals(userInput.nextLine(), "exit")) {

                if(userInput.nextLine().equalsIgnoreCase("exit")){
                    repl.command("exit", "exit");
                }

                interpreter = new Interpreter(battery, repl);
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

    private void SharedResource() {

    }

    private void update(){
    }


}