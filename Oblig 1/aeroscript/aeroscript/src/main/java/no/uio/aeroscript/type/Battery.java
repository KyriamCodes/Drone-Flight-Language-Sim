package no.uio.aeroscript.type;

public class Battery {
    //defines the start variables.
    //did not make a constructor for this class as we see no point in having it
    //everything used will start off with default values which we can manually change if needed (rare tho)
    protected float batteryLevel = 100;
    protected float altitude = 0;
    protected float travelledDistance = 0;
    protected Point currentPoint = new Point(0,0);
    protected float lookingTowards = 0;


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

    public float getAltitude() {return altitude;}

    public float getTravelledDistance() {return travelledDistance;}

    public Point getCoordinate() {return currentPoint;}

    public void setCoordinate(Point newPoint) {currentPoint = newPoint;}


    //action-functions
    public void depleteBattery(float percent) {
        batteryLevel -= Math.abs(percent);
        if (batteryLevel < 0) {
            throw new IndexOutOfBoundsException("There is not enough battery to execute this task");
        }
        else if (batteryLevel <= 20) {
            System.out.println("WARNING! LOW BATTERY ON DRONE: " + batteryLevel + "%");
            System.out.println(this);

            lowBatteryWarning();
        }
        else {
            System.out.println(this);
        }
        //when warning triggers, the battery percentage will print twice.
        //i think this is ok to REALLY warn the user like "hey.... charge yo shi"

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
//        if (interrupted) {
//            obstacleWarning;
//        }
        float usage = (float) ((distance * 0.5) + (time * 0.1) + speed);

        travelledDistance += Math.abs(distance);

        depleteBattery(usage);
    }


    //For point movement
    public void moveUsage(float distance, float angle, float time, float speed) {
//        if (interrupted) {
//            obstacleWarning;
//        }

        float usage = (float) ((distance * 0.7) + (time * 0.1) + speed);

        lookingTowards += angle;
        travelledDistance += Math.abs(distance);
        depleteBattery(usage);
    }


    public void turnUsage(float angle, float time, float speed) {
        float usage = (float) ((angle * 0.3) + (time * 0.1) + speed);

        lookingTowards += angle;
        lookingTowards %= 360;
        depleteBattery(usage);
    }


    public void ascendUsage(float distance, float time, float speed) {
        altitude += distance; //adds the distance traveled to altitude
        travelledDistance += distance;

        float usage = (float) ((distance * 0.6) + (time * 0.1) + speed);

        depleteBattery(usage);
    }


    public void descendToGround(float time, float speed) {
        //        if (interrupted) {
//            obstacleWarning;
//        }

        float usage = (float) ((altitude * 0.2) + (time * 0.1) + speed);

        travelledDistance += altitude; //we go from the height to 0, adds this to keep track
        altitude = 0;    //goes to the ground, the alt resets because we are on ground

        depleteBattery(usage);
    }


    //we will (at some point) allow people to descend to heights lower than when they started
    public void descendInAir(float distance, float time, float speed) {
        //        if (interrupted) {
//            obstacleWarning;
//        }

        float usage = (float) ((distance * 0.2) + (time * 0.1) + speed);

        travelledDistance += distance;
        altitude -= Math.abs(distance);

        depleteBattery(usage);

    }


    public Object lowBatteryWarning() {
        //todo
        return null;
    }

    public Object obstacleWarning() {
        //todo
        return null;
    }



    @Override
    public String toString() {
        return "------------------------------------------------------------------------------------\n" +
                "Current altitute: " + altitude +"m\n" +
                "Distance traveled: " + Float.toString((float) Math.round(travelledDistance
                * 100) /100) + "m\n" +
                "Current battery level: " + batteryLevel + "%\n" +
                "Current position: " + currentPoint.toString() + "\n"
                + "------------------------------------------------------------------------------------\n";
    }
}