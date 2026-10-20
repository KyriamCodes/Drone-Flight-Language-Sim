package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.event.EventType;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;
import java.util.Objects;
import no.uio.aeroscript.ast.expr.Node;

public class AcTurn extends Statement {
    private float angle;
    private float time = 0;
    private float speed = 0;
    private String leftOrRight;

    public AcTurn(Battery battery, String leftOrRight, Node angle) {
        super(battery);
        float angleNumber = angle.asNumber(angle.evaluate());
        if(Objects.equals(leftOrRight, "right")){this.angle = angleNumber;}
        else{this.angle = (float) ((-1) * angleNumber);}
    }

    public AcTurn(Battery battery, Node angle, String leftOrRight, Float time, Float speed) {
        super(battery);
        float angleNumber = angle.asNumber(angle.evaluate());
        if(Objects.equals(leftOrRight, "right")){this.angle = angleNumber;}
        else{this.angle = (-1) * angleNumber;}

        this.time = time;
        this.speed = speed;
    }

    @Override
    public EventType execute() {
        if (angle > 0){leftOrRight = "Left";}
        else if (angle < 0){leftOrRight = "Right";}

        System.out.println("Turning the drone " + Math.abs(angle) + " degrees..."
                + leftOrRight);
        
        return battery.turnUsage(angle, time, speed);
    }
}
