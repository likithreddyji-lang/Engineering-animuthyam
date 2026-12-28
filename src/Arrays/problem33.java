package Arrays;

import java.util.Arrays;

public class problem33 {
    public static void main(String[] args) {
        int arr[]={1,2};
        int n=arr.length;
        int arr1[]={};
        int m=arr1.length;
        int newArray[]=new int[n+m];
        for(int i=0;i<newArray.length;i++){
            newArray[i]=arr[i];

        }
        System.out.println(Arrays.toString(arr));
    }
}
