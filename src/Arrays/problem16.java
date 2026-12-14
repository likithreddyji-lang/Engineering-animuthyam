package Arrays;

public class problem16 {
    public static void main(String[] args) {
        //count of positive ,negative and zero
        int arr[]={-1,0,5,-3,2};
        int postiveCount=0;
        int negativeCount=0;
        int zeroCount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                negativeCount++;
            }else if(arr[i]>0){
                postiveCount++;
            }else{
                zeroCount++;
            }
        }
        System.out.println(postiveCount);
        System.out.println(negativeCount);
        System.out.println(zeroCount);
    }
}
