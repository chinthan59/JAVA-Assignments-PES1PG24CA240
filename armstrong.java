public class armstrong {
    public static void main(String[] args){
        int num=153;
        int originalNum=num;
        int total=0;

        while(num!=0){
            int digit=num%10;
            num=num/10;
            int sum=digit*digit*digit;
            total=total+sum;
        }
        if(total==originalNum){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not an Armstrong number");
        }
    }
}
