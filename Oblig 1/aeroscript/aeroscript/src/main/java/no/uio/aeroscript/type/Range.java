package no.uio.aeroscript.type;

import java.util.Random;

public class Range {
    public final float lowEnd;
    public final float highEnd;

    public Range(float lowEnd, float highEnd) {
        this.lowEnd = lowEnd;
        this.highEnd = highEnd;
    }

    public float randomRange() {
        return new Random().nextFloat(lowEnd, highEnd);
    }
}
