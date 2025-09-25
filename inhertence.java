class Animal {
    void sound(){
        System.out.println("Animal makes a sound");
    } 
}
class Dog extends Animal {
    void bark(){
        System.out.println("Dog barks");
    } 
}
public class inhertence {
    public static void main(String[] args){
        Animal d=new Animal();
        //Dog dog=new Dog();
        d.sound();
        //d.bark();
    }
}
