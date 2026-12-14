package Arrays;

public class problem20 {
    public static void main(String[] args) {
        //sum of elemts at odd index starts feom index 0
        int arr[]={1,2,3,4};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(i%2==1){
                sum+=arr[i];
            }

        }
        System.out.println(sum);
    }
}
