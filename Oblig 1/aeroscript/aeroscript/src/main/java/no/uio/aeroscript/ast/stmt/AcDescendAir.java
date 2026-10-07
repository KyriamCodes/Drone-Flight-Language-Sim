//package no.uio.aeroscript.ast.stmt;
//
//import no.uio.aeroscript.ast.expr.Node;
//import no.uio.aeroscript.type.Battery;
//
//class AcDescendAir extends Statement {
//    protected final Node distanceNode;
//    protected float time = 0;
//    protected float speed = 0;
//
//    public AcDescendAir(Battery drone, Node distanceNode, Float time, Float speed) {
//        super(drone);
//        this.distanceNode = distanceNode;
//        this.time = time;
//        this.speed = speed;
//    }
//
//    @Override
//    public Object evaluate() {
//        float distance = asNumber(distanceNode);
//        System.out.println("Descending ....");
//
//        battery.descendInAir(distance, time, speed);
//
//        return this;
//    }
//}