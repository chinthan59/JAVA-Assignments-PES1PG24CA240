import java.util.InputMismatchException;
import java.util.Scanner;

public class TestCustomExc {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try{
            int s1=sc.nextInt();
            int s2=sc.nextInt();
            int s3=sc.nextInt();
             if (s1<0 || s1>100 || s2<0 || s2>100 || s3<0 || s3>100){
                throw new Exception("Scores must be between 0 and 100");
            }
            int avg=(s1+s2+s3)/3;

            if (avg>=90 && avg<=100){
                System.out.println("Grade A");
            }
            else if(avg>=75){
                System.out.println("Grade B");
            }
            else if(avg>=60){
                System.out.println("Grade C");
            }
            else if(avg<60){
                System.out.println("Grade d");
            }
        }
        catch(ArithmeticException e){
            System.out.println("Error: "+e);
        }
        catch(InputMismatchException el){
            System.out.println("Error:"+el);
        }
        catch(Exception en){
            System.out.println("Error: "+en);
        }
        System.out.println("Rest of the code");
    }
}
