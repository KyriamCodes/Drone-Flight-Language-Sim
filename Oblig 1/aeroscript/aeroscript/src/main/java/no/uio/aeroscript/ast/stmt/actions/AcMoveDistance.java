package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;

public class AcMoveDistance extends Statement {
    protected Node distance;
    protected Node time;
    protected Node speed;


    public AcMoveDistance(Battery battery, Node distance, Node time, Node speed) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }


    @Override
    public void execute() {
        System.out.println("Moving drone...");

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