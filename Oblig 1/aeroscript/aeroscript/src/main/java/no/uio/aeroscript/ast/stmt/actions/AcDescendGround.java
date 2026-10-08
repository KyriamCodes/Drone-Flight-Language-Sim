package no.uio.aeroscript.ast.stmt.actions;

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

    //For no time and speed
    public AcDescendGround(Battery battery) {
        super(battery);
        time = null;
        speed = null;
    }

    @Override
    public void execute() {
        System.out.println("Descending to ground");
        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }


        battery.descendToGround(timeNumber, speedNumber);

    }
}