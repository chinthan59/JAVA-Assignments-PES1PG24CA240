abstract class Animal{
    abstract void sound();
}
public class AnonymousClassExample {
    public static void main(String[] args) {
        Animal dog=new Animal(){
            void sound(){
                System.out.println("Woof Woof");
            }
        };
        dog.sound();
    }
}
