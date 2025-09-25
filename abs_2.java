abstract class Sunstar{
    abstract void printInfo();
}

class Employee extends Sunstar{
    void printInfo(){
        System.out.println("Employee Name: John Doe");
        System.out.println("Employee ID: 12345");
    }
}

public class abs_2 {
    public static void main(String[] args) {
        Sunstar S = new Employee();
        S.printInfo();
    }
}
