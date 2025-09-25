class TestTC{
    public static void main(String[] args){
        try {
            int a=10/0;
        }
        catch(ArithmeticException e){
            System.out.println("Error is "+e);
        }
        System.out.println("Rest of the code");
    }
}