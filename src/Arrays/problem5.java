package Arrays;

public class problem5 {
    public static void main(String[] args) {
        //largest element
        int arr[]={4,9,2};
        int largest=arr[0];
        for(int i=0;i<arr.length;i++){
            int max=arr[i];
            if(max>largest){
                largest=max;
            }
        }
        System.out.println(largest);
    }
}
