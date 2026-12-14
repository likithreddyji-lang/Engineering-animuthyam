package Arrays;

public class problem4 {
    public static void main(String[] args) {
        //average
        //average caluculate chesetapudu we may get decimal values hence we want num or demon as float
        int arr[]={2,4,6,8};
        int count=0;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            count++;
        }
        float avg=(float)sum/count;
        System.out.println(avg);
    }
}
