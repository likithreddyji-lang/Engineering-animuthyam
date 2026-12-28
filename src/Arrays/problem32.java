package Arrays;

import java.util.Arrays;

public class problem32 {
    public static void main(String[] args) {
        //2 arrays into single array
        int arr[]={1,2};
        int n=arr.length;
        int arr2[]={3,4};
        int m=arr.length;
        int arr3[]=new int[n+m];
        for(int i=0;i<arr.length;i++){
            arr3[i]=arr[i];
            arr3[arr.length+i]=arr2[i];
        }
        System.out.println(Arrays.toString(arr3));
    }
}
