package no.uio.aeroscript.type;

public class Point {
    public final float pointX;
    public final float pointY;

    public Point(float pointX, float pointY) {
        this.pointX = pointX;
        this.pointY = pointY;
    }

    public Float getX() {
        return pointX;
    }

    public Float getY() {
        return pointY;
    }


    @Override
    public String toString() {
        return "Point(" + pointX + ", " + pointY + ")";
    }
}
