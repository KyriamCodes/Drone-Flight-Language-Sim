package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.Typechecks.Type;
import no.uio.aeroscript.Typechecks.TypeError;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDescendAir extends Statement {
    protected Node distance;
    protected Node time;
    protected Node speed;


    public AcDescendAir(Battery battery, Node distance, Node time, Node speed) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }

    @Override
    public void typeCheck(){
        Type distanceType = distance.typeCheck();

        if(distanceType != Type.NUM && distanceType != Type.RANGE){
            throw new TypeError("Distance is not a Number or Range type in AcDescendAir");
        }

        if (time != null) {
            Type timeType = time.typeCheck();


            if(timeType != Type.NUM && timeType != Type.RANGE){
                throw new TypeError("Time is not a Number or Range type in AcDescendAir");
            }
        }

        if (speed != null) {
            Type speedType = speed.typeCheck();

            if (speedType != Type.NUM && speedType != Type.RANGE) {
                throw new TypeError("Speed is not a Number or Range type in AcDescendAir");
            }
        }
    }

    @Override
    public void execute() {
        //turns the nodes into numbers they can read
        float distanceNumber = distance.asNumber(distance.evaluate());
        float timeNumber = 0;
        float speedNumber = 0;

        System.out.println("Descending by " + distanceNumber + " meters...");

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        battery.descendInAir(distanceNumber, timeNumber, speedNumber);
    }
}