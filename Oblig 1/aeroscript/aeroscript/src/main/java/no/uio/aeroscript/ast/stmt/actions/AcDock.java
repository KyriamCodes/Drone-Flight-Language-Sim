package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDock extends Statement {
    public AcDock(Battery battery) {
        super(battery);
    }

    @Override
    public void execute() {
        System.out.println("Docking Drone ....\n");
        battery.dockUsage();
        
    }
}