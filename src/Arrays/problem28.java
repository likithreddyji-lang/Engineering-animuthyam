package Arrays;

import java.util.Arrays;

public class problem28 {
    public static void main(String[] args) {
        //bubble sort algorithm
        int arr[]={5,2,8,1};
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }

            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
    //method to sort array
    //int arr[]={5,2,8,1};
     //   Arrays.sort(arr);
       // System.out.println(Arrays.toString(arr));
}
