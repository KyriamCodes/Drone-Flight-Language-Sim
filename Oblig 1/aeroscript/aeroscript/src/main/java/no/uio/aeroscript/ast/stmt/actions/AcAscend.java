package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.typechecks.TypeError;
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
    public void typeCheck(){
        //typecheck to see if all the different values we get in are valid to use
        Type distanceType = distance.typeCheck();

        if(distanceType != Type.NUM && distanceType != Type.RANGE){
            throw new TypeError("Distance is not a Number or Range type in AcAscend");
        }

        if (time != null) {
            Type timeType = time.typeCheck();

            if(timeType != Type.NUM && timeType != Type.RANGE){
                throw new TypeError("Time is not a Number or Range type in AcAscend");
            }
        }

        if (speed != null) {
            Type speedType = speed.typeCheck();

            if (speedType != Type.NUM && speedType != Type.RANGE) {
                throw new TypeError("Speed is not a Number or Range type in AcAscend");
            }
        }
    }

    @Override
    public void execute() {
        //turns the nodes into numbers they can read
        float distanceNumber = distance.asNumber(distance.evaluate());

        System.out.println("Ascending drone by " + distanceNumber + " meters...");

        //we add these extra values here in case time and speed are null, so we don't send null into the battery and get an error
        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        //sends the information to battery
        battery.ascendUsage(distanceNumber, timeNumber, speedNumber);
    }
}