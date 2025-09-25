abstract class Animal{
    abstract void makeSound();
    void eat(){
        System.out.println("Eating...");
    }
}

class Dog extends Animal{
    void makeSound(){
        System.out.println("Bark");
    }
}
public class abstract_class {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.makeSound();
        dog.eat();
    }
}
