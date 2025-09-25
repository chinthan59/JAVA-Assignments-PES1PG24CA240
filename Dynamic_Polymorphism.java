class Fruits{
    public void color(){
        System.out.println("Parent:Fruits are colorful");
    }
}

class Mango extends Fruits{
    @Override
    public void color(){
        System.out.println("Child:Mango is yellow");
    }
}
public class Dynamic_Polymorphism {
    public static void main(String[] args) {
        Fruits f=new Mango();
        f.color();
    }
}