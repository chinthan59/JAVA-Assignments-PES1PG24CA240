public class p1{
    void multiply(int a){
        for(int i=1;i<=10;i++){
            System.out.println(a+"*"+i+"="+(a*i));
        }
    }
    public static void main(String[] args) {
        p1 obj=new p1();
        obj.multiply(5);
    }    
}