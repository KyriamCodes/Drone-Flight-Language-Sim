//package no.uio.aeroscript.ast.stmt;
//
//import no.uio.aeroscript.ast.expr.Node;
//import no.uio.aeroscript.type.Battery;
//import no.uio.aeroscript.type.Point;
//
//import java.util.List;
//
//public class ActionNode extends Statement {
//
//    //Starts up with coordinates set to x=0, y=0 as default:
//    private Point currentCoordinate = new Point(0,0);
//    public Battery battery;
//
//    //vv I wanna change this at some point! vv
//    private String action = null;
//    protected List<Node> arguments = null;
//    private Node pointNode = null;
//    private Point moveTo = null;
//    //^^^ this is buns ^^^
//
//
//    public ActionNode(Battery battery) {
//        this.battery = battery;
//    }
//
//
//    private Node duration = null;
//    private Node speed = null;
//
//
//    public ActionNode(String action, List<Node> arguments) {
//        this.action = action;
//        this.arguments = arguments;
//    }
//
//
//    public ActionNode(String action, Node node) {
//        this.action = action;
//        this.pointNode = node;
//    }
//
//
//    public ActionNode() {
//    }
//
//
//    @Override
//    public Object evaluate() {
//
//        if(action == "Ascend"){
//            this.acAscend(asNumber(arguments.getFirst()));
//        } else if (action == "MoveTo") {
//            return "FUCK";
//
//        }
//
//        return null;
//    }
//
//
//
//
//    //For test Functions:
//    public Point getPoint(){
//        return currentCoordinate;
//    }
//    public float getX(){
//        return currentCoordinate.getX();
//    }
//    public float getY(){
//        return currentCoordinate.getY();
//    }
//
//    public Battery getBattery(){
//        return battery;
//    }
//
//    public void setDuration(Node duration) {
//        this.duration = duration;
//    }
//    public void setSpeed(Node speed) {
//        this.speed = speed;
//    }
//
//
//    @Override
//    public String toString() {
//        return battery.toString();
//    }
//}
