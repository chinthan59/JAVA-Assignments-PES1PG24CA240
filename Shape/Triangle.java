package Shape;

public class Triangle {
    private double height,breadth;
    public void setTriangle(double hg,double br){
        height=hg;
        breadth=br;
    }
    public void area(){
        double area=0.5 * height *breadth;
        System.out.println("Area of traiangle :"+area);
    }
}
