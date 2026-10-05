package no.uio.aeroscript.type;

import no.uio.aeroscript.type.Point;

public class Battery {
    protected float batteryLevel = 100; //starts fully charges with 100%
    protected float alt = 0;
    protected float travelledDistance = 0;
    //defines the start variables.
    //did not make a constructor for this class as we see no point in having it
    //everything used will start off with default values which we can manually change if needed (rare tho)

    //get- and set-functions:
    public float getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(float newLevel) {
        if (newLevel > 100) {
            throw new IndexOutOfBoundsException("Battery level can not be above 100%: " + newLevel);
        }

        batteryLevel = newLevel;
    }

    public float getAlt() {
        return alt;
    }

    public float getTravelledDistance() {
        return travelledDistance;
    }


    //action-functions
    public void depleteBattery(float percent) {
        if (batteryLevel - percent < 0) {
            throw new IndexOutOfBoundsException("There is not enough battery to execute this task");
        }

        batteryLevel -= percent;
        if (batteryLevel <= 20) {
            System.out.println("WARNING! LOW BATTERY ON DRONE: " + batteryLevel + "%");
        }
        //when warning triggers, the battery percentage will print twice.
        //i think this is ok to REALLY warn the user like "hey.... charge yo shi"

        System.out.println(this);   //prints the overridden battery level for each call
    }


    public void dockUsage() {
        depleteBattery(alt);
        travelledDistance += alt;

        //TODO: return to point (0,0) after point is implemented
        //resets the variables for the next trip:
        batteryLevel = 100;
        alt = 0;
        travelledDistance = 0;
    }


    public void dockUsage(float time, float speed) {
        float usage = (float) (alt + (time * 0.1) + speed);

        depleteBattery(usage);
        
        //resets the variables for the next trip:
        batteryLevel = 100;
        alt = 0;
        travelledDistance = 0;
    }

    //if distance given, and not a point
    public void moveUsage(float distance, float time, float speed) {
        float usage = (float) ((distance * 0.5) + (time * 0.1) + speed);

        depleteBattery(usage);
        travelledDistance += distance;
    }


    public void moveUsage(float distance) {
        float usage = (float) ((distance * 0.5));

        depleteBattery(usage);
        travelledDistance += distance;
    }


    //move with point
    public void moveUsage(Point point, float time, float speed) {

    }

    public void moveUsage(Point point) {

    }


    public void turnUsage(float angle, float time, float speed) {
        float usage = (float) ((angle * 0.3) + (time * 0.1) + speed);

        depleteBattery(usage);
    }


    public void turnUsage(float angle) {
        float usage = (float) ((angle * 0.3));

        depleteBattery(usage);
    }



    public void ascendUsage(float distance) {
        travelledDistance += travelledDistance;

        float usage = (float) (distance * 0.6);

        depleteBattery(usage);
        alt += distance;
        travelledDistance += distance;
    }

    public void ascendUsage(float distance, float time, float speed) {
        travelledDistance += travelledDistance;

        float usage = (float) ((distance * 0.6) + (time * 0.1) + speed);

        depleteBattery(usage);
        alt += distance;
        travelledDistance += distance;
    }


    public void descendToGround(float time, float speed) {
        float usage = (float) ((alt * 0.2) + (time * 0.1) + speed);
        depleteBattery(usage);

        travelledDistance += alt; //we go from the height to 0, adds this to keep track
        alt = 0;    //goes to the ground, the alt resets because we are on ground
    }

    public void descendToGround() {
        float usage = (float) ((alt * 0.2));
        depleteBattery(usage);

        travelledDistance += alt; //we go from the height to 0, adds this to keep track
        alt = 0;    //goes to the ground, the alt resets because we are on ground
    }


    //we will allow people to descend to heights lower than when they started
    public void descendInAir(float distance, float time, float speed) {
        float usage = (float) ((distance * 0.2) + (time * 0.1) + speed);

        depleteBattery(usage);

        travelledDistance += distance; //we go from the height to 0, adds this to keep track
        alt -= distance;
    }

    public void descendInAir(float distance) {
        float usage = (float) ((distance * 0.2));
        depleteBattery(usage);

        travelledDistance += distance; //we go from the height to 0, adds this to keep track
        alt -= distance;
    }



    @Override
    public String toString() {
        return "Current altitute: " + alt +"m\n" +
                "Distance travelled: " + travelledDistance + "m\n" +
                "Current battery level: " + batteryLevel + "%\n";
    }
}