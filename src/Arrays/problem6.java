package Arrays;

public class problem6 {
    public static void main(String[] args) {
        //smallest
        int arr[]={4,9,2};
        int smallest=arr[0];
        for(int i=0;i<arr.length;i++){
            int min=arr[i];
            if(min<smallest){
                smallest=min;
            }

        }
        System.out.println(smallest);
    }
}
