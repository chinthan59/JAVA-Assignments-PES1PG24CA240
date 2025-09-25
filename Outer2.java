public class Outer2 {
    private static String staticMessage="Welcome to Java";

    static class nested{
        void show(){
            System.out.println(staticMessage);
        }
    }

    public static void main(String[] args){
        Outer2.nested nes=new Outer2.nested();
        nes.show();
    }
}
