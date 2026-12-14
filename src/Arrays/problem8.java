package Arrays;

public class problem8 {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        //odd index elemeny index print
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                System.out.println(arr[i]);
            }
        }
    }
}
