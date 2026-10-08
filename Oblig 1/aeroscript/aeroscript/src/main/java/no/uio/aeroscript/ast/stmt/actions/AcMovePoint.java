package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.expr.PointNode;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;


public class AcMovePoint extends Statement {
    protected Point targetPoint;

    public AcMovePoint(Battery battery, Point targetPoint) {
        super(battery);
        this.targetPoint = targetPoint;
    }

    @Override
    public void execute() {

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

        battery.moveUsage(currentToNew, angle);
    }
}

