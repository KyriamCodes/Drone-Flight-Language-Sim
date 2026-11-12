package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.typechecks.TypeError;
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
    public void typeCheck(){
        //typecheck to see if all the different values we get in are valid to use
        if (time != null) {
            Type timeType = time.typeCheck();


            if(timeType != Type.NUM && timeType != Type.RANGE){
                throw new TypeError("Time is not a Number or Range type in AcDescendGround");
            }
        }

        if (speed != null) {
            Type speedType = speed.typeCheck();

            if (speedType != Type.NUM && speedType != Type.RANGE) {
                throw new TypeError("Speed is not a Number or Range type in AcDescendGround");
            }
        }
    }

    @Override
    public void execute() {
        System.out.println("Descending to ground" + " meters...");

        //we add these extra values here in case time and speed are null, so we don't send null into the battery and get an error
        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        //Sends the information to battery
        battery.descendToGround(timeNumber, speedNumber);
    }
}