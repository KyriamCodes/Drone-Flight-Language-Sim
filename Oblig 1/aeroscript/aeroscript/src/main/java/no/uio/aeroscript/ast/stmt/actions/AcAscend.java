package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcAscend extends Statement {
    protected final Node distance;
    protected Node time;
    protected Node speed;

    public AcAscend(Battery battery, Node distance, Node time, Node speed) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }

    @Override
    public EventType execute() {
        //turns the nodes into numbers they can read
        float distanceNumber = distance.asNumber(distance.evaluate());

        System.out.println("Ascending drone by " + distanceNumber + " meters...");

        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        return battery.ascendUsage(distanceNumber, timeNumber, speedNumber);
    }
}