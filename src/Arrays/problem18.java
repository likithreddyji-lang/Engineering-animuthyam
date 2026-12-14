package Arrays;

public class problem18 {
    public static void main(String[] args) {
        //is my value in an array
        int arr[]={3,6,9};
        int num=6;
        boolean value=false;
        for(int i=0;i<arr.length;i++) {
            if (arr[i] == num) {
                value = true;
            }
        }
        System.out.println(value);
    }
}
