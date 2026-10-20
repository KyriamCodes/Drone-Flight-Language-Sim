package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDescendAir extends Statement {
    protected Node distance;
    protected Node time;
    protected Node speed;


    public AcDescendAir(Battery battery, Node distance, Node time, Node speed) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }

    @Override
    public EventType execute() {
        //turns the nodes into numbers they can read
        float distanceNumber = distance.asNumber(distance.evaluate());
        float timeNumber = 0;
        float speedNumber = 0;

        System.out.println("Descending by " + distanceNumber + " meters...");

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        return battery.descendInAir(distanceNumber, timeNumber, speedNumber);
    }
}