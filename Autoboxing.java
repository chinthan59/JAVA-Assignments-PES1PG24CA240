public class Autoboxing {
    public static void main(String[] args) {
        int num = 10;
        Integer wrappedNum=num;

        System.out.println("Autoboxing Example:");
        System.out.println("Primitive int: " + num);
        System.out.println("Wrapped Integer: " + wrappedNum);

        Integer anotherWrappedNum = 20;
        int unboxedNum = anotherWrappedNum;
        System.out.println("Unboxing Example:");
        System.out.println("Wrapped Integer: " + anotherWrappedNum);
        System.out.println("Unboxed int: " + unboxedNum);

        System.out.println("\nAutoboxing in Collections:");
        java.util.List<Integer> list = new java.util.ArrayList<>();
        list.add(100);
        list.add(200);

        for (Integer i : list) {
            System.out.println("List item: " + i);
        }

        int sum=0;
        for(int i: list){
            sum+=i;
        }
        System.out.println("Sum of list items: " + sum);
    }
}
