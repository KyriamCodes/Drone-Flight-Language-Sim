package no.uio.aeroscript.type;

public class Point {
    public final float pointX;
    public final float pointY;

    public Point(float pointX, float pointY) {
        this.pointX = pointX;
        this.pointY = pointY;
    }

    public Float getX() { return pointX; }

    public Float getY() {
        return pointY;
    }

    //The logic of how points are treated by operators.
    public Point pointMath(String operator, Point point1, Point point2){

        float point1X = point1.getX();
        float point1Y = point1.getY();
        float point2X = point2.getX();
        float point2Y = point2.getY();

        switch (operator) {
            case "PLUS":
                float outX = point1X + point2X;
                float outY = point1Y + point2Y;
                return new Point(outX, outY);

            case "MINUS":
                float outX = point1X + point2X;
                float outY = point1Y + point2Y;
                return new Point(outX, outY);

            case "TIMES":
                float outX = point1X + point2X;
                float outY = point1Y + point2Y;
                return new Point(outX, outY);


            float outX = point1X + point2X;
            float outY = point1Y + point2Y;

            return new Point(outX, outY);
        }
    }

    @Override
    public String toString() {
        return "Point(" + pointX + ", " + pointY + ")";
    }
}
