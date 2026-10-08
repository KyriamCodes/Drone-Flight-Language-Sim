package no.uio.aeroscript.type;

public class Battery {
    protected float batteryLevel = 100; //starts fully charges with 100%
    protected float altitude = 0;
    protected float travelledDistance = 0;
    protected Point currentPoint = new Point(0,0);
    protected float lookingTowards = 0;

    //defines the start variables.
    //did not make a constructor for this class as we see no point in having it
    //everything used will start off with default values which we can manually change if needed (rare tho)

    //get- and set-functions:
    public float getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(float newLevel) {
        if (newLevel > 100 || newLevel < 0) {
            throw new IndexOutOfBoundsException("Battery level can not be above 100% or less than 0: " + newLevel);
        }

        batteryLevel = newLevel;
    }

    public float getAltitude() {
        return altitude;
    }

    public float getTravelledDistance() {
        return travelledDistance;
    }

    public Point getCoordinate() {
        return currentPoint;
    }

    public void setCoordinate(Point newPoint) {currentPoint = newPoint;}


    //action-functions
    public void depleteBattery(float percent) {
        if (batteryLevel - Math.abs(percent) < 0) {
            throw new IndexOutOfBoundsException("There is not enough battery to execute this task");
        }

        batteryLevel -= Math.abs(percent);
        if (batteryLevel <= 20) {
            System.out.println("WARNING! LOW BATTERY ON DRONE: " + batteryLevel + "%");
        }
        //when warning triggers, the battery percentage will print twice.
        //i think this is ok to REALLY warn the user like "hey.... charge yo shi"

        System.out.println(this);   //prints the overridden battery level for each call
    }


    public void dockUsage() {
        depleteBattery(altitude);
        travelledDistance += altitude;

        //resets the variables for the next trip:
        batteryLevel = 100;
        altitude = 0;
        travelledDistance = 0;

        //Position gets reset to (0,0) in ActionNode
    }


    public void dockUsage(float time, float speed) {
        float usage = (float) (altitude + (time * 0.1) + speed);

        depleteBattery(usage);
        
        //resets the variables for the next trip:
        batteryLevel = 100;
        altitude = 0;
        travelledDistance = 0;
    }

    //if distance given, and not a point
    public void moveUsage(float distance, float time, float speed) {
        float usage = (float) ((distance * 0.5) + (time * 0.1) + speed);

        depleteBattery(usage);
        travelledDistance += Math.abs(distance);
    }


    public void moveUsage(float distance) {
        float usage = (float) ((distance * 0.5));

        depleteBattery(usage);
        travelledDistance += Math.abs(distance);
    }


    public void moveUsage(float distance, float angle) {
        float usage = (float) ((distance * 0.5));

        lookingTowards += angle;
        travelledDistance += Math.abs(distance);
        depleteBattery(usage);


    }



    //move with point
    public void moveUsage(Point point, float time, float speed) {

    }


    public void turnUsage(float angle, float time, float speed) {
        float usage = (float) ((angle * 0.3) + (time * 0.1) + speed);

        lookingTowards += angle;
        lookingTowards %= 360;
        depleteBattery(usage);
    }


    public void turnUsage(float angle) {
        float usage = (float) ((angle * 0.3));
        lookingTowards += angle;
        lookingTowards %= 360;
        depleteBattery(usage);
    }



    public void ascendUsage(float distance, float time, float speed) {
        altitude += distance; //adds the distance traveled to altitude
        travelledDistance += distance;

        float usage = (float) ((distance * 0.6) + (time * 0.1) + speed);

        depleteBattery(usage);
        altitude += distance;
        travelledDistance += distance;
    }


    public void ascendUsage(float distance) {
        altitude += distance; //adds the distance traveled to altitude
        travelledDistance += distance;

        float usage = (float) (distance * 0.6);

        depleteBattery(usage);
    }


    public void descendToGround(float time, float speed) {
        float usage = (float) ((altitude * 0.2) + (time * 0.1) + speed);
        depleteBattery(usage);

        travelledDistance += altitude; //we go from the height to 0, adds this to keep track
        altitude = 0;    //goes to the ground, the alt resets because we are on ground
    }

    public void descendToGround() {
        float usage = (float) ((altitude * 0.2));
        depleteBattery(usage);

        travelledDistance += altitude; //we go from the height to 0, adds this to keep track
        altitude = 0;    //goes to the ground, the alt resets because we are on ground
    }


    //we will (at some point) allow people to descend to heights lower than when they started
    public void descendInAir(float distance, float time, float speed) {
        float usage = (float) ((distance * 0.2) + (time * 0.1) + speed);

        depleteBattery(usage);

        travelledDistance += distance; //we go from the height to 0, adds this to keep track
        altitude -= distance;
    }

    public void descendInAir(float distance) {
        if (distance < 0) {
            distance = Math.abs(distance);  //we allow for negative values, but only use positive ones
        }
        //since we allow for negative values, we do not check if it is positive
        float usage = (float) ((distance * 0.2));
        depleteBattery(usage);

        altitude -= distance;
        travelledDistance += distance; //we go from the height to 0, adds this to keep track
    }



    @Override
    public String toString() {
        return "Current altitute: " + altitude +"m\n" +
                "Distance traveled: " + Float.toString((float) Math.round(travelledDistance
                * 100) /100) + "m\n" +
                "Current battery level: " + batteryLevel + "%\n" +
                "Current position: " + currentPoint.toString() + "\n"
                ;
    }
}