package Arrays;

public class problem15 {
    public static void main(String[] args) {
        //second smallest
        int arr[]={5,9,3,7};
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        int min2=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=min&&arr[i]<min2){
                min2=arr[i];
            }

        }
        System.out.println(min2);
    }
}
