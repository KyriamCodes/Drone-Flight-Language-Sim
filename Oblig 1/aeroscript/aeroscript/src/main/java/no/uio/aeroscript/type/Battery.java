package main.java.no.uio.aeroscript.type;

//todo: how to tackle the point and how we define the coordinates (ie. how we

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
        batteryLevel = newLevel;
    }

    public float getAlt() {
        return alt;
    }

    public float getTravelledDistance() {
        return travelledDistance;
    }


    //action-functions
    public float depleteBattery(float percent) {
        if (batteryLevel - percent < 0) {
            throw new IndexOutOfBoundsException("There is not enough battery to execute this task");
        }

        batteryLevel =- percent;
        if (batteryLevel <= 20) {
            System.out.println("WARNING! LOW BATTERY ON DRONE: " + batteryLevel + "%");
        }
        //when warning triggers, the battery percentage will print twice.
        //i think this is ok to REALLY warn the user like "hey.... charge yo shi"

        System.out.println(this);   //prints the overridden battery level for each call (like aske abt in the task)

        return batteryLevel;   //todo: should we remove?
    }


    public void dockUsage() {
        //TODO: it is not gonna get any arguments, it is automatically go to base and recharge to full
        //TODO: how the fuck am i gonna get the speed and time to dock with NO argumnents dawg

        //resets the variables for the next trip:
        batteryLevel = 100;
        alt = 0;
        travelledDistance = 0;
    }


    public void moveUsage(float distance, float time, float speed) {
        //TODO
    }

    //TODO: define a moveUsage for points in constructor
    //public void moveUsage(Point point, )

    public void turnUsage(float angle, float time, float speed) {
        float usage = (float) ((angle * 0.3) + (time * 0.1) + speed);

        depleteBattery(usage);
    }



    public void ascendUsage(float distance, float time, float speed) {
        alt += distance; //adds the distance travelled to altitude
        travelledDistance += travelledDistance;

        float usage = (float) ((distance * 0.6) + (time * 0.1) + speed);

        depleteBattery(usage);
    }



    public void descendUsage(float time, float speed) {
        float usage = (float) ((alt * 0.2) + (time * 0.1) + speed);
        depleteBattery(usage);

        travelledDistance += alt; //we go from the height to 0, adds this to keep track
        alt = 0;    //goes to the ground, the alt resets because we are on ground
    }



    @Override
    public String toString() {
        return "Current altitute: " + alt +"m\n" +
                "Distance travelled: " + travelledDistance + "m\n" +
                "Current battery level: " + batteryLevel + "%\n";
    }
}