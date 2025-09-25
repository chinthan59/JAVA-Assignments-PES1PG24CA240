package Shape;

public class Square {
    private double side;
    public void setSquare(double s){
        side=s;
    }
    public void area(){
        double area=side*side;
        System.out.println("Area of circle :"+area);
    }
}
