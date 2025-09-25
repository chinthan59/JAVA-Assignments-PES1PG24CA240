class A{
    void displayA(){
        System.out.println("Class A method");
    }
}
class B extends A{
    void displayB(){
        System.out.println("Class B method");
    }
}
class C extends A{
    void displayC(){
        System.out.println("Class C method");
    }
}

public class mult_inherit {
    public static void main(String[] args){
        B b=new B();
        b.displayA();
        b.displayB();

        C c=new C();
        c.displayA();
        c.displayC();
    }    
}
