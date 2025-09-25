import java.util.Arrays;
public class minmaxArray {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5};
        int min=arr[0];
        int max=arr[0];
        /*for(int i=0;i<arr.length;i++){
            if (arr[i]<min){
                min=arr[i];
            }
            if (arr[i]>max){
                max=arr[i];
            }
        }*/
        Arrays.sort(arr);
        min=arr[0];
        max=arr[arr.length-1];
        System.out.println("Minimum value is: "+min);
        System.out.println("Maximum value is: "+max);
    }
}
