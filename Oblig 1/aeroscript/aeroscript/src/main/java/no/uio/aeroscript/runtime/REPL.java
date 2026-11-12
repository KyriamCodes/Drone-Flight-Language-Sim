package no.uio.aeroscript.runtime;

import no.uio.aeroscript.ast.event.Event;
import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.stmt.ProgramNode;

import java.time.Duration;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Objects;
import java.util.function.Function;

class Command {
    private final String name;
    protected final REPL repl;
    private final Function<String, Boolean> command;
    private final String help;
    private final boolean requiresParameter;
    private final String parameterHelp;


    //Builds the command received from user or predetermined by program.
    public Command(String name, REPL repl, Function<String, Boolean> command, String help, boolean requiresParameter,
                   String parameterHelp) {
        this.name = name;
        this.repl = repl;
        this.command = command;
        this.help = help;
        this.requiresParameter = requiresParameter;
        this.parameterHelp = parameterHelp;
    }

    public String getName() {
        return name;
    }

    public String getHelp() {
        return help;
    }

    public String getParameterHelp() {
        return parameterHelp;
    }

    public boolean execute(String param) {
        if (requiresParameter && Objects.equals(param, "")) {
            System.out.println(name + " requires a parameter: " + parameterHelp);
            return false;
        }

        return command.apply(param);
    }
}

//Handles runtime-events.
public class REPL {
    private final HashMap<String, Command> commands = new HashMap<>();
    private boolean terminating = false;
    protected ProgramNode program;

    public REPL(ProgramNode program) {
        this.program = program;
        initCommands();
    }

    public boolean isTerminating() {
        return terminating;
    }

    //Prints everytime the repl finishes a command.
    private void printRepl(String str) {
        System.out.println("MO-out> " + str);
    }


    //Builds the input passed to the command Class above.
    public boolean command(String str, String param) {
        LocalTime start = LocalTime.now();
        boolean result;

        if (str.equals("help")) {
            for (Command cmd : commands.values()) {
                System.out.printf("%11s - %s%n\n", cmd.getName(), cmd.getHelp());
                if (!Objects.equals(cmd.getParameterHelp(), "")) {
                    System.out.printf("%14s\n", cmd.getParameterHelp());
                }
            }
            result = false;
        } else {
            Command cmd = commands.get(str);

            if (cmd == null) {
                printRepl("Unknown command: " + str + ". Type \"help\" to get a list of available commands");
                result = false;
            } else {
                try {
                    cmd.execute(param);
                    result = true;
                } catch (Exception e) {
                    printRepl("Command " + str + " " + param + " caused an exception. Internal state may be inconsistent");
                    result = false;
                }
            }
        }

        float time = Duration.between(start, LocalTime.now()).toMillis() / 1000f;
        printRepl("Command executed in " + time + " seconds\n");

        return result;
    }


    //All valid system commands repl can call.
    private void initCommands() {
        commands.put("help", new Command("help", this, (param) -> false, "Shows commands in program", false, ""));

        // for command "message" we get the message passed as parameter, we need to add
        // the trigger for the listener
        commands.put("message", new Command("message", this, param -> {
            boolean handled = program.dispatch(new Event(EventType.MESSAGE, param));

            if (!handled) {
                printRepl("No matching message reaction for: " + param);
                return false;
            }
            return true;
        }, "Only available when Message event encountered!", true, ""));// Send a message to the listener, true, The message to send

        commands.put("info", new Command("info", this, (param) -> {
            printRepl("Heap: " + program.toString());
            return true;
        }, "Prints the information on the heap", false, ""));

        commands.put("exit", new Command("exit", this, (param) -> {
            terminate();
            return true;
        }, "Exits the REPL", false, ""));

        commands.put("obstacle", new Command("obstacle", this, param -> {
            boolean handled = program.dispatch(new Event(EventType.OBSTACLE, null));

            if (!handled) {
                printRepl("No obstacle reaction is defined for the current execution.");
                return false;
            }

            printRepl("Obstacle registered.");
            return true;
        }, "Only available when Obstacle event encountered!", false, "")); //Registers an obstacle in the drone's path

        commands.put("lowbattery", new Command("lowbattery", this, param -> {
            boolean handled = program.dispatch(new Event(EventType.LOW_BATTERY, null));

            if (!handled) {
                printRepl("No lowbattery reaction is defined for the current execution.");
                return false;
            }

            return true;

        }, "Only available when lowbattery event encountered!", false, "")); //Registers a low-battery in the drone's path
    }

    public void terminate() {
        System.out.println("Terminating the REPL");
        this.terminating = true;
    }

}
