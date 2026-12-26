package Arrays;

public class problem26 {
    public static void main(String[] args) {
        //rotate the array by k times
        int arr[]={1,2,3,4,5};
        int k=2;
        for(int j=1;j<=k;j++){
            int temp=arr[0];
            for(int i=1;i<arr.length;i++){
                arr[i-1]=arr[i];
            }
            arr[arr.length-1]=temp;
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
