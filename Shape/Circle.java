package Shape;

public class Circle {
    private double radius;
    public void setCircle(double rad){
        radius=rad;
    }
    public void area(){
        double area=0.5 * 3.14 *radius;
        System.out.println("Area of circle: "+area);
    }
}
