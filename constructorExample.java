public class constructorExample {
    constructorExample(){
        System.out.println("Default constructor called");
    }
    constructorExample(int age,String name){
        System.out.print("Parameterised constructor:");
        System.out.println("AGE:"+age+" "+"Name:"+name);
    }
    constructorExample(String message){
        System.out.println("Constructor with message:"+message);
    }

    public static void main(String[] args) {
        constructorExample o1=new constructorExample();
        constructorExample o2=new constructorExample(18,"Luffy");
        constructorExample o3=new constructorExample("hello");
    }
}
