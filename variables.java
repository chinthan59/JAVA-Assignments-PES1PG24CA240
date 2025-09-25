public class variables {
    int instanceVar=10;
    //static int statVar=20; --ststic variable                           
    int statVar=30;//instance variable

    public void display(){
        int localVar=30;
        System.out.println(instanceVar);
        System.out.println(statVar);
        System.out.println(localVar);
    }

    public static void main(String[] args){
        variables obj=new variables();
        obj.display();
        //System.out.println(variables.statVar);
        System.out.println(obj.statVar); //instance variables can be acccesed using objects.
    }
}
