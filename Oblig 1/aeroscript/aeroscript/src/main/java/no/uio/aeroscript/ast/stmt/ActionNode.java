package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;

import java.util.List;

public class ActionNode extends Statement {

    //Starts up with coordinates set to x=0, y=0 as default:
    private Point currentCoordinate = new Point(0,0);
    public Battery battery;

    //vv I wanna change this at some point! vv
    private String action = null;
    protected List<Node> arguments = null;
    private Node pointNode = null;
    private Point moveTo = null;
    //^^^ this is buns ^^^


    public ActionNode(Battery battery) {
        this.battery = battery;
    }


    private Node duration = null;
    private Node speed = null;


    public ActionNode(String action, List<Node> arguments) {
        this.action = action;
        this.arguments = arguments;
    }


    public ActionNode(String action, Node node) {
        this.action = action;
        this.pointNode = node;
    }


    public ActionNode() {
    }


    @Override
    public Object evaluate() {

        if(action == "Ascend"){
            this.acAscend(asNumber(arguments.getFirst()));
        } else if (action == "MoveTo") {
            return "FUCK";

        }

        return null;
    }

    public void acDock(){
        battery.dockUsage();

        currentCoordinate = new Point(0,0);
    }

    public void acMovePoint(Point newCoords){
        float newX = newCoords.getX();
        float newY = newCoords.getY();
        float oldX = currentCoordinate.getX();
        float oldY = currentCoordinate.getY();

        float origoToCurrent = (float) Math.sqrt(Math.pow(newX,2) + Math.pow(newY,2));
        float origoToNew = (float) Math.sqrt(Math.pow(oldX,2) + Math.pow(oldY,2));

        float cross = oldX * newY - newX * oldY;
        float dot = oldX * newX + oldY * newY;
        float angle = (float) Math.atan2(cross, dot);
        float currentToNew = (float) Math.sqrt((Math.pow(origoToCurrent,2) + Math.pow(origoToNew,2))
                                - (2 * origoToCurrent * origoToNew * Math.cos(angle)));


        currentCoordinate = newCoords;

        battery.moveUsage(currentToNew, currentCoordinate, angle);
    }

    public void acMoveMeter(String XorY,float meters){
        if(XorY.equalsIgnoreCase("X")){
            float newXVal = currentCoordinate.getX() + meters;
            currentCoordinate = new Point(newXVal,currentCoordinate.getY());

            battery.moveUsage(meters, currentCoordinate);

        }
        else if(XorY.equalsIgnoreCase ("Y")) {
            float newYVal = currentCoordinate.getY() + meters;
            currentCoordinate = new Point(currentCoordinate.getX(),newYVal);

            battery.moveUsage(meters, currentCoordinate);

        }else{
            throw new IllegalArgumentException("Invalid arguments to acMoveMeter operation");
        }

    }

    //Turns the drone n degrees from its current angle.
    public void acTurn(float degrees){
        battery.turnUsage(degrees);
    }

    public void acAscend(float meters){
        battery.ascendUsage(meters);

    }

    public void acDescend(){
        battery.descendToGround();
    }


    //For test Functions:
    public Point getPoint(){
        return currentCoordinate;
    }
    public float getX(){
        return currentCoordinate.getX();
    }
    public float getY(){
        return currentCoordinate.getY();
    }

    public Battery getBattery(){
        return battery;
    }

    public void setDuration(Node duration) {
        this.duration = duration;
    }
    public void setSpeed(Node speed) {
        this.speed = speed;
    }


    @Override
    public String toString() {
        return battery.toString();
    }
}
