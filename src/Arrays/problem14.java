package Arrays;

public class problem14 {
    public static void main(String[] args) {
        //second largest element in an array
        int arr[]={5,9,3,7};
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }

        }
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=max&&arr[i]>max2){
                max2=arr[i];
            }
        }
        System.out.println(max2);
    }
}
