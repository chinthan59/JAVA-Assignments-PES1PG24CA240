abstract class Appliance{
    abstract void turnOn();
}

class WashinngMachine extends Appliance{
    void turnOn(){
        System.out.println("Washing Machine is now ON");
    }
}

class Refregerator extends Appliance{
    void turnOn(){
        System.out.println("Refrigerator is now ON");
    }
}

public class EL2 {
    public static void main(String[] args) {
        Appliance app1=new WashinngMachine();
        app1.turnOn();

        Appliance app2=new Refregerator();
        app2.turnOn();
    }
}
