//package no.uio.aeroscript.ast.stmt;
//
//import no.uio.aeroscript.ast.expr.Node;
//import no.uio.aeroscript.ast.expr.NumberNode;
//import no.uio.aeroscript.type.Battery;
//
//class AcTurn extends Statement {
//    private final Node angleNode;
//    private float time = 0;
//    private float speed = 0;
//
//    public AcTurn(Battery battery, Node angleNode) {
//        super(battery);
//        this.angleNode = angleNode;
//    }
//
//    public AcTurn(Battery battery, Node angleNode, Float time, Float speed) {
//        super(battery);
//        this.angleNode = angleNode;
//        this.time = time;
//        this.speed = speed;
//    }
//
//    @Override
//    public Object evaluate() {
//        float angle = asNumber(angleNode);
//        System.out.println("Turning the drone ...");
//        battery.turnUsage(angle, time, speed);
//
//        return this;
//    }
//}
