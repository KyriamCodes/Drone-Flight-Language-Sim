//package no.uio.aeroscript.ast.stmt;
//
//import no.uio.aeroscript.ast.expr.Node;
//import no.uio.aeroscript.ast.expr.NumberNode;
//import no.uio.aeroscript.type.Battery;
//
//class AcMoveDistance extends Statement {
//    protected Node distance;
//    protected float time = 0;
//    protected float speed = 0;
//
//    public AcMoveDistance(Battery battery, Node distance) {
//        super(battery);
//        this.distance = distance;
//    }
//
//    public AcMoveDistance(Battery battery, Node distance, float time, float speed) {
//        super(battery);
//        this.distance = distance;
//        this.time = time;
//        this.speed = speed;
//    }
//
//    @Override
//    public Object evaluate() {
//        float fDistance = asNumber(distance);
//        battery.moveUsage(fDistance, time, speed);
//
//        return this;
//    }
//}