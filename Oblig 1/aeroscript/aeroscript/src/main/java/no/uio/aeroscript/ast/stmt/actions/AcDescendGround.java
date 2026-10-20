package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDescendGround extends Statement {
    protected Node time;
    protected Node speed;

    //For time and speed inputs
    public AcDescendGround(Battery battery, Node time, Node speed) {
        super(battery);
        this.time = time;
        this.speed = speed;
    }


    @Override
    public EventType execute() {
        System.out.println("Descending to ground" + " meters...");
        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }


        return battery.descendToGround(timeNumber, speedNumber);
    }
}