public class TestExp {
    public static void main(String[] args) {
        int[] num={2,4,6,8};
        int[] den={2,0,2};
        for(int i=0;i<4;i++)
            try{
                System.out.println(num[i]/den[i]);
            }
            catch(ArithmeticException e){
                System.out.println("Error: Division by zero is not allowed.");
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Error: Array index is out of bounds.");
            }
            System.out.println("Rest of the code");
        }
    }    
