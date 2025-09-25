public class OuterClass {
    private String outerMessage="Hello from Outer Class";
    class InnerClass{
        void display(){
            System.out.println(outerMessage);
        }
    }
    void createInner(){
        InnerClass inner=new InnerClass();
        inner.display();
    }

    public static void main(String[] args){
        OuterClass outer=new OuterClass();
        outer.createInner();

        OuterClass.InnerClass inner= outer.new InnerClass();
        inner.display();
    }
}
