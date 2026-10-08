package no.uio.aeroscript.ast.stmt.actions;

import no.uio.aeroscript.ast.stmt.Statement;
import no.uio.aeroscript.type.Battery;

public class AcAscend extends Statement {
    private float distance;
    protected float time = 0;
    protected float speed = 0;

    public AcAscend(Battery battery, float distance) {
        super(battery);
        this.distance = distance;
    }

    public AcAscend(Battery battery, float distance, float time, float speed) {
        super(battery);
        this.distance = distance;
        this.time = time;
        this.speed = speed;
    }

    @Override
    public void execute() {
        System.out.println("Ascending drone ...");
        battery.ascendUsage(distance, time, speed);

    }
}