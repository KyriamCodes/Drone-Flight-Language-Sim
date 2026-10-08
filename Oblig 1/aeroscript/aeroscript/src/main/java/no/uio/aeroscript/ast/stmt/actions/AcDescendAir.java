package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcDescendAir extends Statement {
    protected float distance;
    protected float time = 0;
    protected float speed = 0;

    //For time and speed inputs:
    public AcDescendAir(Battery drone, float distance, Float time, Float speed) {
        super(drone);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }

    //For no time and speed
    public AcDescendAir(Battery drone, float distance) {
        super(drone);
        this.distance = distance;
    }

    @Override
    public void execute() {
        System.out.println("Descending ....");

        battery.descendInAir(distance, time, speed);
    }
}