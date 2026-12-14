package Arrays;

public class problem19 {
    public static void main(String[] args) {
        //elements grater than avarege
        int arr[]={2,4,6,8};
        int sum=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            count++;
        }
        float avg=sum/(float)count;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>avg){
                System.out.println(arr[i]);
            }
        }
    }
}
