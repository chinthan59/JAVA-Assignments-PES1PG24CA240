public class Outer3 {
    private String outerData="Outer Class Data";
    void outerMethod(){
        int localvar=20;
        class LocalInner{
            void display(){
                System.out.println("Accessing: "+outerData);
                System.out.println("Local variable: "+localvar);
            }
        }
        LocalInner inner=new LocalInner();
        inner.display();
    }
    public static void main(String[] args){
        Outer3 outer=new Outer3();
        outer.outerMethod();
    }
}
