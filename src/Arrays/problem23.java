package Arrays;

public class problem23 {
    public static void main(String[] args) {
        //right rotate an array
        int arr[]={1,2,3,4};
        int temp=arr[arr.length-1];
        for(int i=arr.length-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=temp;

        for(int k=0;k<arr.length;k++){
            System.out.println(arr[k]);
        }
    }
}
