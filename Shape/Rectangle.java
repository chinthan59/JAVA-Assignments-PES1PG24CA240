package Shape;

public class Rectangle {
    private double height,breadth;
    public void setRect(double hg,double br){
        height=hg;
        breadth=br;
    }
    public void area(){
        double area= height * breadth;
        System.out.println("Area of Rectangle :"+area);
    }
}
