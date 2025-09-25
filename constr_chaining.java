public class constr_chaining {
    String name;
    int age;
    constr_chaining(String name,int age){
        this.name=name;
        this.age=age;
    }
    constr_chaining(String name){
        this(name,18);
    }
    void display(){
        System.out.println("Name: "+name+", Age: "+age);
    }

    public static void main(String[] args){
        constr_chaining o1=new constr_chaining("Nograj");
        o1.display();
    }
}
