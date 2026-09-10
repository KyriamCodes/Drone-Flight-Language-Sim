package no.uio.aeroscript.type;

import java.util.Random;

public class Range {
    public float lowEnd;
    public float highEnd;

    public Range(float lowEnd, float highEnd) {
        this.lowEnd = lowEnd;
        this.highEnd = highEnd;
    }

    public Range(float highEnd) {
        this.lowEnd = 0;
        this.highEnd = highEnd;
    }

    public Range() {
        this.lowEnd = 0;
        this.highEnd = 0;
    }

    public float randomRange() {
        if (lowEnd == 0 && highEnd == 0) {
            return new Random().nextFloat(0, 120);   //binds it to 120 because that is the max height of most drones
        } else if (lowEnd == 0) {
            return new Random().nextFloat(0, highEnd);
        }

        return new Random().nextFloat(lowEnd, highEnd);
    }

    @Override
    public String toString() {
        return "[" + lowEnd + ", " + highEnd + "]";
    }
}
