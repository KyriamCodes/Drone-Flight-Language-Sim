package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.NumberNode;
import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;

public class AcMoveDistance extends Statement {
    protected float distance;
    protected float time = 0;
    protected float speed = 0;
    protected String XorY = null;

    public AcMoveDistance(Battery battery, float distance, String XorY) {
        super(battery);
        this.distance = distance;
        this.XorY = XorY;
    }

    public AcMoveDistance(Battery battery, float distance, float time, float speed, String XorY) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
        this.XorY = XorY;
    }

    //For interpreter
    public AcMoveDistance(Battery battery, Node node) {
        super(battery);
    }

    @Override
    public void execute() {
        battery.moveUsage(distance, time, speed);

        if(XorY.equalsIgnoreCase("X")){
            float newXVal = battery.getCoordinate().getX() + distance;
            battery.setCoordinate(new Point(newXVal, battery.getCoordinate().getY()));

            battery.moveUsage(distance);

        }
        else if(XorY.equalsIgnoreCase ("Y")) {
            float newYVal = battery.getCoordinate().getY() + distance;
            battery.setCoordinate(new Point(battery.getCoordinate().getX() ,newYVal));

            battery.moveUsage(distance);

        }else{
            throw new IllegalArgumentException("Invalid arguments to acMoveMeter operation");
        }
    }
}