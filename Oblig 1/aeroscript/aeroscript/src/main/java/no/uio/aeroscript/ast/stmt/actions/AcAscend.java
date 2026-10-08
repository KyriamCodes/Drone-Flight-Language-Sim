package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcAscend extends Statement {
    protected final Node distance;
    protected Node time;
    protected Node speed;

    //when no speed or time is given
    public AcAscend(Battery battery, Node distance) {
        super(battery);
        this.distance = distance;
    }

    public AcAscend(Battery battery, Node distance, Node time, Node speed) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }

    @Override
    public void execute() {
        System.out.println("Ascending drone ...");

        //turns the nodes into numbers they can read
        float distanceNumber = distance.asNumber(distance.evaluate());
        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        battery.ascendUsage(distanceNumber, timeNumber, speedNumber);
    }
}