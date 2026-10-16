package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDock extends Statement {
    Node time;
    Node speed;

    public AcDock(Battery battery, Node time, Node speed) {
        super(battery);
        this.time = time;
        this.speed = speed;
    }

    @Override
    public EventType execute() {
        System.out.println("Docking Drone ....");

        //turns the nodes into numbers they can read
        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        return battery.dockUsage(timeNumber, speedNumber);
    }
}