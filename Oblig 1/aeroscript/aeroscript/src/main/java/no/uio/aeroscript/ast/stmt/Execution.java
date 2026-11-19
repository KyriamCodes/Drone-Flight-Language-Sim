package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.runtime.REPL;
import no.uio.aeroscript.type.Battery;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Execution extends Statement{
    private final String id;
    private final String nextId;
    private final List<Statement> statements;
    private final boolean start;
    private final Scanner scanner = new Scanner(System.in);
    private boolean exiting = false;
    public String newExecute;

    public Execution(Battery battery, String id, String nextId, boolean start) {
        super(battery);
        this.id = id;
        this.nextId = nextId;
        this.statements = new ArrayList<>();
        this.start = start;
    }

    //different get-statements
    public void addStatement(Statement statement) {
        statements.add(statement);
    }

    public String getId() {
        return id;
    }

    public String getNextId() {
        return nextId;
    }
    public boolean getExiting(){
        return exiting;
    }

    public List<Statement> getStatements() {
        return statements;
    }

    public boolean isStart() {
        return start;
    }

    //checks if we have a reaction matching the reaction we get in, and returns the next id of this event
    public String reactionList(Event event) {
        for (Statement statement : statements) {
            if (statement instanceof Reaction reaction
                    && reaction.matches(event)) {
                return reaction.getNewNextId();
            }
        }

        return null;
    }

    @Override
    public void typeCheck() {
        //typechecks every statement
        for (Statement statement: statements) {
            statement.typeCheck();
        }
    }

    //this has to be here because Statement has an abstract function that requires it
    @Override
    public void execute() {}

    //this is the execute we use, that takes in the repl and acts correspondingly
    public Execution execute(REPL repl) {
        for (Statement statement : statements) {
            if (statement == null){
                continue;
            }

            //if we get a reaction we check what kind of reaction it is
            if (statement instanceof Reaction) {

                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.MESSAGE)){
                    String message = (((Reaction) statement).getEvent()).getMessage();
                    this.newExecute = ((Reaction) statement).getNewNextId();

                    System.out.println("Encountered message event!\nType '" + message
                            + "' to execute: " + newExecute);

                    //checks userInput to see if it corresponds to any keywords we have
                    String userInput = scanner.nextLine();

                    //makes a loop, so if the user types help or info, the program does not stop afterwards
                    while(userInput.equalsIgnoreCase("help") || userInput.equalsIgnoreCase("info")
                    || !userInput.equalsIgnoreCase(message)){

                        //sends the command to the repl
                        if(userInput.equalsIgnoreCase("help")){
                            repl.command("help","help");

                            userInput = scanner.nextLine();
                        }

                        else if(userInput.equalsIgnoreCase("info")){
                            repl.command("info","info");

                            userInput = scanner.nextLine();
                        }

                        //for if the user types exit after typing "help" or "info"
                        else if(userInput.equalsIgnoreCase("exit")){
                            System.out.println("Exiting...");
                            repl.command("exit","exit");
                            exiting = true;

                            break;
                        }

                        //if the command is not recognized, it asks the user until it gets the right answer
                        else if(!userInput.equalsIgnoreCase(message)){
                            System.out.println("Input not recognized...\nTry again..\n");

                            System.out.println("Encountered message event!\nType '" + message
                                    + "' to execute: " + newExecute);

                            userInput = scanner.nextLine();

                        }
                    }

                    if (exiting) {
                        break;
                    }

                    if(userInput.equalsIgnoreCase("exit")){
                        System.out.println("Exiting...");
                        repl.command("exit","exit");
                        exiting = true;

                        break;  //breaks the program-loop, which stops the program
                    }

                    //at this point, the message is guaranteed to correspond
                    repl.command("message", message);
                }

                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.OBSTACLE)){
                    String newExecute = ((Reaction) statement).getNewNextId();


                    System.out.println("Encountered obstacle event!" +
                            "\nType what obstacle you encountered to execute: " + newExecute +
                            "\nType no to skip\n" +
                            "Type exit to stop the program\n");

                    String userInput = scanner.nextLine();

                    //allows the user to type in the repl-commands in obstacle
                    while(userInput.equalsIgnoreCase("help") || userInput.equalsIgnoreCase("info")){

                        if(userInput.equalsIgnoreCase("help")){
                            repl.command("help","help");

                            userInput = scanner.nextLine();
                        }

                        if(userInput.equalsIgnoreCase("info")){
                            repl.command("info","info");

                            userInput = scanner.nextLine();
                        }

                        if(userInput.equalsIgnoreCase("exit")){
                            System.out.println("Exiting...");
                            repl.command("exit","exit");
                            exiting = true;

                            break;
                        }


                    }
                    
                    if (exiting) {
                        break;
                    }

                    if (userInput.equalsIgnoreCase("exit")) {
                        repl.command("exit", "exit");
                        exiting = true;

                        break;
                    }

                    //checks if there is an obstacle
                    // if there is, it sends the command to repl. if not, it skips
                    if (!userInput.equalsIgnoreCase("no")) {
                        repl.command("obstacle", newExecute);

                    }

                }

                //checks if the low battery is triggered before it decides if it executes reaction or skips it
                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.LOW_BATTERY)){

                    System.out.println("Encountered lowbattery event!");

                    if(battery.getBatteryLevel() < 20){
                        System.out.println("Battery is too low!");

                        repl.command("lowbattery","lowbattery");

                        break;

                    }else{
                        System.out.println("Battery level is sufficient, skipping event...\n");
                    }


                }
            }
            //this will not be a reaction, and we can execute it like normal
            statement.execute();
        }
        return null;
    }


    @Override
    public String toString() {
        ArrayList<String> list = new ArrayList<>();

        for (Statement s : statements){
            if(s != null) {
                list.add(s.toString());
                list.add("    ");
            }
        }

        return "Execution{" + "\nid='" + id +'\'' + ", \nstatements=" +
     list + ", \nnextId ='" + nextId + '\'' + '}';
    }
}
