package Arrays;
import java .util.*;

public class problem31 {
    //copying arrays
    public static void main(String[] args) {
        int arr[]={1,2,3};
        int n=arr.length;
        int newArray[]=new int[n];
        for(int i=0;i<newArray.length;i++){
            newArray[i]=arr[i];
        }
        //rembember this for just to print like an array
        System.out.println(Arrays.toString(newArray));

    }
}
