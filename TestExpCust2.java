import java.util.Scanner;

public class TestExpCust2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try{
            String n1=sc.next();
            String n2=sc.next();
            String ct=n1+n2;
            System.out.println(ct);

            int l=sc.nextInt();
            int r=sc.nextInt();
            System.out.println(ct.substring(l,r));
            if(l<0 || r>ct.length()){
                throw new StringIndexOutOfBoundsException("Invalid range");
            }
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("Error: "+e.getMessage());
        }
        catch(NumberFormatException el){
            System.out.println("Error: "+el);
        }
        catch(Exception en){
            System.out.println("Error: "+en);
        }
        System.out.println("Rest of the code");
    }
}
