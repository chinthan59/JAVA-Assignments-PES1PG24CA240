import Shape.Circle;
import Shape.Triangle;
import Shape.Square;
import Shape.Rectangle;
public class CalculateArea {
    public static void main(String[] args){
        Circle c=new Circle();
        Triangle t=new Triangle();
        Square s=new Square();
        Rectangle r=new Rectangle();
        c.setCircle(5.0);
        c.area();
        t.setTriangle(2.0,4.0 );
        t.area();
        s.setSquare(4.0);
        s.area();
        r.setRect(4.0, 5.0);
        r.area();
    }
}
