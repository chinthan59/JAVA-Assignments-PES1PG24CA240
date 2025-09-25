import java.util.*;

public class CountDuplicates {
    public static void main(String[] args) {
        int[] arr = {4, 5, 9, 4, 9, 2, 7, 5, 9};

        Arrays.sort(arr);
        int count = 1;

        System.out.println("Duplicate elements and their counts:");
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                if (count > 1) {
                    System.out.println(arr[i - 1] + " → " + count + " times");
                }
                count = 1;
            }
        }
        if (count > 1) {
            System.out.println(arr[arr.length - 1] + " → " + count + " times");
        }
    }
}
