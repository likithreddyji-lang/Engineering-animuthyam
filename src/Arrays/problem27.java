package Arrays;

public class problem27 {
    public static void main(String[] args) {
        //even numbers first then odd numbers
        int arr[]={1,2,3,4};
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;

            }

        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
