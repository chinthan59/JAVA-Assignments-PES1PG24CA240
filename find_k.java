public class find_k {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,7};
        int k=8;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==k){
                System.out.println("Element found at index: "+i);
                return;
            }
            if (i==arr.length-1){
                System.out.println("Element not found");
            }
        }
    }
}
