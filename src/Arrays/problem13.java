package Arrays;

public class problem13 {
    public static void main(String[] args) {
        //in an array first element index and last element index
        int [] arr={4,2,4,7,4};
        for(int i=0;i<arr.length;i++){
            if(i==0){
                System.out.println(arr[0]+"index is"+i);
            }
            if(i==arr.length-1){
                System.out.println(arr[arr.length-1]+"index is"+i);
            }
        }
    }
}
