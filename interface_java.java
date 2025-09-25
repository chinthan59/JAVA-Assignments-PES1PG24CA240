interface Printable {
    void print();   
}
interface Showable {
    void show();
}
class Documnet implements Printable, Showable {
    public void print() {
        System.out.println("Printing Document");
    }
    public void show() {
        System.out.println("Showing Document");
    }
}

public class interface_java {
    public static void main(String[] args) {
        Documnet doc = new Documnet();
        doc.print();
        doc.show();
    }
}
