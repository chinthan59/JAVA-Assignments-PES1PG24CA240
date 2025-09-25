abstract class Transport{
    abstract void move();
}

class Car extends Transport{
    void move(){
        System.out.println("Car is moving");
    }
}

class Airplane extends Transport{
    void move(){
        System.out.println("Airplane is flying");
    }
}
public class EL3 {
    public static void main(String[] args) {
        Transport t1 = new Car();
        t1.move();

        Transport t2 = new Airplane();
        t2.move();
    }
}
