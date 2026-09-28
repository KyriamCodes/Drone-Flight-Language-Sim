package main.java.no.uio.aeroscript.type;

public class Battery {
    protected float batteryLevel;
    protected float alt = 0;
    protected float travelledDistance = 0;

    public Battery(int battery) {
        batteryLevel = battery;
    }

    public Battery() {
        batteryLevel = 100; //if no amount is given as a prerequisite, its automatically 100%
    }

    public float getBatteryLevel() {
        return batteryLevel;
    }

    public float depleteBattery(float percent) {
        if (batteryLevel - percent < 0) {
            throw new IndexOutOfBoundsException("There is not enough battery to execute this task");
        }

        batteryLevel = batteryLevel - percent;
        //System.out.println("Current battery level: " + batteryLevel);     //don't need this here; its gonna dock anyways

        return batteryLevel;
    }

    public String lowBatteryWarning() {
        if (batteryLevel> 20) {
            return null;
        }

        return "WARNING! LOW BATTERY ON DRONE: " + batteryLevel + "%";
    }

    public void dockUsage() {
        //TODO: it is not gonna get any arguments, it is automatically go to base and recharge to full

        //resets the variables for the next trip:
        batteryLevel = 100;
        alt = 0;
        travelledDistance = 0;
    }

    public void moveUsage(float distance, float time, float speed) {
        //TODO
    }

    //public void moveUsage(Point point, )

    public void turnUsage(float angle, float time, float speed) {

    }

    public void ascendUsage(float distance, float time, float speed) {
        alt += distance; //adds the distance travelled to altitude

        float usage = (float) ((distance * 0.6) + (time * 0.1) + speed);

        depleteBattery(usage);
    }

    public void descendUsage(float time, float speed) {
        //todo
        alt = 0;
    }
}