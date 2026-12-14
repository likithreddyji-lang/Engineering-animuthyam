package Arrays;

public class problem24 {
    public static void main(String[] args) {
        //swap first and last element
        int arr[]={1,2,3};
        int temp=arr[0];
        arr[0]=arr[arr.length-1];
        arr[arr.length-1]=temp;
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
