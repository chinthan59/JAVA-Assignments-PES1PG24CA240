public class TestThrow {
    static void validate(int age){
        if(age<18)
            throw new ArithmeticException("Not valid");
        else
            System.out.println("Welcome to vote");
    }
    public static void main(String args[]){
        try{
            validate(17);
        }
        catch(ArithmeticException e){
            System.out.println("Error: "+e.getMessage());
        }
        System.out.println("Rest of the code");
    }
}
