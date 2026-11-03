package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.typechecks.TypeError;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;
import java.util.Objects;
import no.uio.aeroscript.ast.expr.Node;

public class AcTurn extends Statement {
    private final Node angle;
    private final Node time;
    private final Node speed;
    private String leftOrRight;


    public AcTurn(Battery battery, Node newAngle, String leftOrRight, Node time, Node speed) {
        super(battery);
        float newAngleNum = newAngle.asNumber(newAngle.evaluate());
        this.time = time;
        this.speed = speed;

        if(Objects.equals(leftOrRight, "left")){
            newAngleNum *= (-1);
        }

        this.angle = new NumberNode(newAngleNum);

    }

    @Override
    public void typeCheck(){
        Type angleType = angle.typeCheck();



        if(angleType != Type.NUM && angleType != Type.RANGE){
            throw new TypeError("Angle is not a Number or Range type in AcTurn");
        }

        if (time != null) {
            Type timeType = time.typeCheck();


            if(timeType != Type.NUM && timeType != Type.RANGE){
                throw new TypeError("Time is not a Number or Range type in AcTurn");
            }
        }

        if (speed != null) {
            Type speedType = speed.typeCheck();

            if (speedType != Type.NUM && speedType != Type.RANGE) {
                throw new TypeError("Speed is not a Number or Range type in AcTurn");
            }
        }

    }

    @Override
    public void execute() {
        if (angle.asNumber(angle.evaluate()) > 0){leftOrRight = "Left";}
        else if (angle.asNumber(angle.evaluate()) < 0){leftOrRight = "Right";}

        float timeNumber = 0;
        float speedNumber = 0;

        System.out.println("Turning the drone " + Math.abs(angle.asNumber(angle.evaluate())) + " degrees..."
                + leftOrRight);

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }
        
        battery.turnUsage(angle.asNumber(angle.evaluate()), timeNumber, speedNumber);
    }
}
