package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDescendAir extends Statement {
    protected Node distance;
    protected Node time;
    protected Node speed;

    //For time and speed inputs:
    public AcDescendAir(Battery battery, Node distance, Node time, Node speed) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }

    //For no time and speed
    public AcDescendAir(Battery drone, Node distance) {
        super(drone);
        this.distance = distance;
        time = null;
        speed = null;
    }

    @Override
    public void execute() {
        System.out.println("Descending ....");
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

        battery.descendInAir(distanceNumber, timeNumber, speedNumber);
    }
}