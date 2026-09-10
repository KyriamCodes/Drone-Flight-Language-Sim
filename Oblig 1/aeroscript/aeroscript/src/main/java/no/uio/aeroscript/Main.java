package no.uio.aeroscript;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.runtime.Interpreter;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        ArrayList<String> listedExpressions = new ArrayList<String>();

        File expressions = new File("C:\\Users\\Kany\\AndroidStudioProjects\\IN2031-Prosject\\Oblig 1\\aeroscript\\aeroscript\\src\\main\\resources\\expressions.aero");

        try (Scanner reader = new Scanner(expressions)) {
            while (reader.hasNextLine()) {
                String data = reader.nextLine();

                listedExpressions.add(data);
            }
            //scanner closes automatically

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        for (String line : listedExpressions) {
            AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(line));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);

            Interpreter interpreter = new Interpreter();
            System.out.println(interpreter.visitExpressionString(parser.expression()));
        }
    }
}