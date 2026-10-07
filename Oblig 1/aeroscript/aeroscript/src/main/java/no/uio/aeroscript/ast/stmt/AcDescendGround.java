//package no.uio.aeroscript.ast.stmt;
//
//import no.uio.aeroscript.type.Battery;
//
//class AcDescendGround extends Statement {
//    protected float time;
//    protected float speed;
//
//    public AcDescendGround(Battery battery, float time, float speed) {
//        super(battery);
//        this.time = time;
//        this.speed = speed;
//    }
//
//    @Override
//    public Object evaluate() {
//        System.out.println("Descending to ground");
//        battery.descendToGround(time, speed);
//
//        return this;
//    }
//}