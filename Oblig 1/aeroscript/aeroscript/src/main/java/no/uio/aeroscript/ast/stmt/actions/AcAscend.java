//package no.uio.aeroscript.ast.stmt;
//
//import no.uio.aeroscript.ast.expr.Node;
//import no.uio.aeroscript.ast.expr.NumberNode;
//import no.uio.aeroscript.type.Battery;
//
//class AcAscend extends Statement {
//    private final Node distanceNode;
//    protected float time = 0;
//    protected float speed = 0;
//
//    public AcAscend(Battery battery, Node distanceNode) {
//        super(battery);
//        this.distanceNode = distanceNode;
//    }
//
//    public AcAscend(Battery battery, Node distanceNode, float time, float speed) {
//        super(battery);
//        this.distanceNode = distanceNode;
//        this.time = time;
//        this.speed = speed;
//    }
//
//    @Override
//    public Object evaluate() {
//        float distance = asNumber(distanceNode);
//        System.out.println("Ascending drone ...");
//        battery.ascendUsage(distance, time, speed);
//
//        return this;
//    }
//}