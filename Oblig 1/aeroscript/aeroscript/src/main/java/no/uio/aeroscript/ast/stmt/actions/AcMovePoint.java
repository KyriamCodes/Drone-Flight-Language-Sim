package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.typechecks.Type;
import no.uio.aeroscript.typechecks.TypeError;
import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.PointNode;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;


public class AcMovePoint extends Statement {
    protected PointNode targetPointNode;
    protected Node time;
    protected Node speed;


    public AcMovePoint(Battery battery, PointNode targetPointNode, Node time, Node speed) {
        super(battery);
        this.targetPointNode = targetPointNode;
        this.time = time;
        this.speed = speed;
    }


    @Override
    public void typeCheck(){
        //typecheck to see if all the different values we get in are valid to use
        Type targetPointNodeType = targetPointNode.typeCheck();

        if(targetPointNodeType != Type.POINT){
            throw new TypeError("Target position is not a Point type in AcMovePoint");
        }

        if (time != null) {
            Type timeType = time.typeCheck();


            if(timeType != Type.NUM && timeType != Type.RANGE){
                throw new TypeError("Time is not a Number or Range type in AcMovePoint");
            }
        }

        if (speed != null) {
            Type speedType = speed.typeCheck();

            if (speedType != Type.NUM && speedType != Type.RANGE) {
                throw new TypeError("Speed is not a Number or Range type in AcMovePoint");
            }
        }
    }


    @Override
    public void execute() {

        Point targetPoint = (Point) targetPointNode.evaluate();
        float timeNumber = 0;
        float speedNumber = 0;

        //we add these extra values here in case time and speed are null, so we don't send null into the battery and get an error
        if (time != null) {
            timeNumber = time.asNumber(time.evaluate());
        }

        if (speed != null) {
            speedNumber = speed.asNumber(speed.evaluate());
        }

        float newX = targetPoint.getX();
        float newY = targetPoint.getY();
        float oldX = battery.getCoordinate().getX();
        float oldY = battery.getCoordinate().getY();

        float origoToCurrent = (float) Math.sqrt(Math.pow(newX,2) + Math.pow(newY,2));
        float origoToNew = (float) Math.sqrt(Math.pow(oldX,2) + Math.pow(oldY,2));

        float cross = oldX * newY - newX * oldY;
        float dot = oldX * newX + oldY * newY;
        float angle = (float) Math.atan2(cross, dot);
        float currentToNew = (float) Math.sqrt((Math.pow(origoToCurrent,2) + Math.pow(origoToNew,2))
                - (2 * origoToCurrent * origoToNew * Math.cos(angle)));


        battery.setCoordinate(targetPoint);
        System.out.println("Moving drone pointwise " + currentToNew + " meters...");

        //sends the information to battery
        battery.moveUsage(currentToNew, angle, timeNumber, speedNumber);
    }
}

