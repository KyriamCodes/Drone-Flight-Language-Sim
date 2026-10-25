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
    private String nextId;
    private final List<Statement> statements;
    private final boolean start;
    private final Scanner scanner = new Scanner(System.in);

    String newExecute;

    public Execution(Battery battery, String id, String nextId, boolean start) {
        super(battery);
        this.id = id;
        this.nextId = nextId;
        this.statements = new ArrayList<>();
        this.start = start;
    }

    public void addStatement(Statement statement) {
        statements.add(statement);
    }

    public String getId() {
        return id;
    }

    public String getNextId() {
        return nextId;
    }


    public void setNextId(String newId) {
        this.nextId = newId ;
    }

    public List<Statement> getStatements() {
        return statements;
    }

    public boolean isStart() {
        return start;
    }

    public String reactionList(Event event) {
        for (Statement statement : statements) {
            if (statement instanceof Reaction reaction
                    && reaction.matches(event)) {
                return reaction.getNewNextId();
            }
        }

        return null;
    }

    //just has to be here rn cus i need repl to be passed in, but also want statements extends
    @Override
    public EventType execute() {return null;}

//    @Override
    public EventType execute(REPL repl) {
        for (Statement statement : statements) {
            if (statement == null){
                continue;
            }

            if (statement instanceof Reaction) {

                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.MESSAGE)){
                    String message = (((Reaction) statement).getEvent()).getMessage();
                    this.newExecute = ((Reaction) statement).getNewNextId();

                    System.out.println("Encountered message event!\nType '" + message
                            + "' to execute: " + newExecute);

                    String userInput = scanner.nextLine();
                    if(userInput.equalsIgnoreCase(newExecute)){
                        //Idk om vi burde terminate programet her elr ikke
                    }


                    //Needs to be handled through repl by program.dispatch
                    // TODO:
                    repl.command("message", message);
                }

                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.OBSTACLE)){
                    String message = (((Reaction) statement).getEvent()).getMessage();
                    String newExecute = ((Reaction) statement).getNewNextId();


                    System.out.println("Encountered obstacle event!" +
                            "\nType what obstacle you encountered" +
                            " to execute: " + newExecute + "\n(Type nothing to skip)\n");

                    String userInput = scanner.nextLine();
                    if(userInput.equalsIgnoreCase("")) {
                        //Needs to be handled through repl by program.dispatch
                        repl.command("obstacle", message);
                    }
                }

                if((((Reaction) statement).getEvent()).getEvent().equals(EventType.LOW_BATTERY)){
                    String message = (((Reaction) statement).getEvent()).getMessage();

                    System.out.println("Encountered lowbattery event!");

                    if(battery.getBatteryLevel() < 20){
                        System.out.println("Battery is too low!");
                        //Initiate emergency landing
                        battery.dockUsage(0,0);

                    }
                    System.out.println("Battery level is sufficient");


                }
            }
            //Alltid null hvis reaction fordi reaction.execute == null
            EventType eventType = statement.execute();

            if (eventType != null) {
                return eventType;
            }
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
