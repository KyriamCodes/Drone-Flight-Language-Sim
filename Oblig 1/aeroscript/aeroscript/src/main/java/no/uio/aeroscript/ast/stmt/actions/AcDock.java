package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.typechecks.TypeError;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDock extends Statement {
    Node time;
    Node speed;

    public AcDock(Battery battery, Node time, Node speed) {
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
                throw new TypeError("Time is not a Number or Range type in AcDock");
            }
        }

        if (speed != null) {
            Type speedType = speed.typeCheck();

            if (speedType != Type.NUM && speedType != Type.RANGE) {
                throw new TypeError("Speed is not a Number or Range type in AcDock");
            }
        }
    }

    @Override
    public void execute() {
        System.out.println("Docking Drone ....");

        //turns the nodes into numbers they can read
        float timeNumber = 0;
        float speedNumber = 0;

        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        //sends the information to battery
        battery.dockUsage(timeNumber, speedNumber);
    }
}