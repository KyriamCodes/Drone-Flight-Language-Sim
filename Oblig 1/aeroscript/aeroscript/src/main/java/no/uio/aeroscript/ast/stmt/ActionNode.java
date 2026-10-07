package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.ast.expr.Node;
import no.uio.aeroscript.ast.expr.PointNode;
import no.uio.aeroscript.type.Battery;
import no.uio.aeroscript.type.Point;
import org.antlr.v4.codegen.model.Action;

import java.awt.*;
import java.util.List;
import java.util.Objects;

public class ActionNode extends Node {
    private final Battery ownBattery = new Battery();
    //Starts up with coordinates set to x=0, y=0 as default:
    private Point currentCoordinate = new Point(0,0);

    //Imagine that wherever the "face" of the drone is looking at first is 0 degrees.


    private final String ACTION;
    private final List<Object> arguments;
    private Node duration;
    private Node speed;

    public ActionNode(String action, List<Object> arguments) {
        this.ACTION = action;
        this.arguments = arguments;
    }

    @Override
    public Object evaluate(){
        switch(ACTION){

            case "":

                float distance = ownBattery.getTravelledDistance();
                System.out.println("Ascending drone ...");
                battery.ascendUsage(distance, time, speed);

            return this;
        }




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
        ownBattery.dockUsage();

        currentCoordinate = new Point(0,0);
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



        System.out.println("Distance traveled: " + Float.toString((float) Math.round(currentToNew
                * 100) /100) + "m" );

        currentCoordinate = newCoords;

        ownBattery.moveUsage(currentToNew, currentCoordinate, angle);
    }

    public void acMoveMeter(String XorY,float meters){
        if(XorY.equalsIgnoreCase("X")){
            float newXVal = currentCoordinate.getX() + meters;
            currentCoordinate = new Point(newXVal,currentCoordinate.getY());

            ownBattery.moveUsage(meters, currentCoordinate);

        }
        else if(XorY.equalsIgnoreCase ("Y")) {
            float newYVal = currentCoordinate.getY() + meters;
            currentCoordinate = new Point(currentCoordinate.getX(),newYVal);

            ownBattery.moveUsage(meters, currentCoordinate);

        }else{
            throw new IllegalArgumentException("Invalid arguments to acMoveMeter operation");
        }

    }

    //Turns the drone n degrees from its current angle.
    public void acTurn(float degrees){
        ownBattery.turnUsage(degrees);
    }

    public void acAscend(float meters){
        ownBattery.ascendUsage(meters);

    }

    public void acDescend(){
        ownBattery.descendToGround();
    }


}
