package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.PointNode;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;

import java.util.List;
import java.util.Objects;

public class ActionNode extends Statement {
    //Starts up with coordinates set to x=0, y=0 as default:
    private Point currentCoordinate = new Point(0,0);
    private Battery ownBattery = new Battery();

    //Imagine that wherever the "face" of the drone is looking at first is 0 degrees.
    private float lookingTowards = 0;
    private float totalDistanceTraveled = 0;
    private float altitude = 0;

    private final String type;
    private final List<Object> arguments;
    private Node duration;
    private Node speed;

    public ActionNode(String name, List<Object> arguments) {
        this.type = name;
        this.arguments = arguments;
    }

    public List<Object> getArguments() {
        return arguments;
    }


    public void setDuration(Node duration) {
        this.duration = duration;
    }
    public void setSpeed(Node speed) {
        this.speed = speed;
    }

    public void acDock(){
        System.out.println(totalDistanceTraveled);
        System.out.println(ownBattery.getBatteryLevel());

        reset();
        ownBattery.dockUsage();

    }

    public void acMovePoint(Point newCoords){
        float newX = newCoords.getX();
        float newY = newCoords.getY();
        float oldX = newCoords.getX();
        float oldY = newCoords.getY();

        float origoToCurrent = (float) Math.sqrt(Math.pow(newX,2) + Math.pow(newY,2));
        float origoToNew = (float) Math.sqrt(Math.pow(oldX,2) + Math.pow(oldY,2));

        float cross = oldX * newY - newX * oldY;
        float dot = oldX * newX + oldY * newY;
        float angle = (float) Math.atan2(cross, dot);
        float currentToNew = (float) Math.sqrt((Math.pow(origoToCurrent,2) + Math.pow(origoToNew,2))
                                - (2 * origoToCurrent * origoToNew * Math.cos(angle)));

        totalDistanceTraveled += currentToNew;
        ownBattery.moveUsage(currentToNew);
        lookingTowards += angle;

        System.out.println("Distance traveled: " + Float.toString((float) Math.round(currentToNew
                * 100) /100) + "m" );

    }

    public void acMoveMeter(String XorY,float meters){
        if(XorY.equalsIgnoreCase("X")){
            float newXVal = currentCoordinate.getX() + meters;
            currentCoordinate = new Point(newXVal,currentCoordinate.getY());

            totalDistanceTraveled+= meters;
            ownBattery.moveUsage(meters);

        }
        else if(XorY.equalsIgnoreCase ("Y")) {
            float newYVal = currentCoordinate.getY() + meters;
            currentCoordinate = new Point(currentCoordinate.getX(),newYVal);

            totalDistanceTraveled+= meters;
            ownBattery.moveUsage(meters);

        }else{
            throw new IllegalArgumentException("Invalid arguments to acMoveMeter operation");
        }

    }

    //Turns the drone n degrees from its current angle.
    public void acTurn(float degrees){
        lookingTowards += degrees;
    }

    public void acAscend(float meters){
        altitude += meters;
        totalDistanceTraveled += meters;
        ownBattery.moveUsage(meters);

    }

    public void acDescend(){
        totalDistanceTraveled += altitude;
        ownBattery.descendToGround();
        altitude = 0;
    }

    public void reset(){
        lookingTowards = 0;
        totalDistanceTraveled = 0;
        altitude = 0;
    }

    @Override
    public void execute() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }

    @Override
    public String toString(){
        String s = type + arguments;
        if (duration != null) {
            s += " for " + duration + "s";
        }
        if (speed != null) {
            s += " at speed " + speed;
        }
        return s;
    }

}
