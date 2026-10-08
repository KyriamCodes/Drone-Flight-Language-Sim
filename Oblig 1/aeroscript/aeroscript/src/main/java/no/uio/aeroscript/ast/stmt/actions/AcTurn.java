package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

import java.util.Objects;

public class AcTurn extends Statement {
    private float angle;
    private float time = 0;
    private float speed = 0;
    private String leftOrRight;

    public AcTurn(Battery battery, String leftOrRight, float angle) {
        super(battery);
        if(Objects.equals(leftOrRight, "right")){this.angle = angle;}
        else{this.angle = (-1) * angle;}
    }

    public AcTurn(Battery battery, float angle, String leftOrRight, Float time, Float speed) {
        super(battery);
        if(Objects.equals(leftOrRight, "right")){this.angle = angle;}
        else{this.angle = (-1) * angle;}

        this.time = time;
        this.speed = speed;
    }

    @Override
    public void execute() {
        System.out.println("Turning the drone " + Math.abs(angle) + " degrees "
                + leftOrRight);
        battery.turnUsage(angle, time, speed);
    }
}
