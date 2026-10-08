package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.type.Battery;

class AcDescendGround extends Statement {
    protected float time;
    protected float speed;

    //For time and speed inputs
    public AcDescendGround(Battery battery, float time, float speed) {
        super(battery);
        this.time = time;
        this.speed = speed;
    }

    //For no time and speed
    public AcDescendGround(Battery battery) {
        super(battery);
    }

    @Override
    public void execute() {
        System.out.println("Descending to ground");
        battery.descendToGround(time, speed);

    }
}