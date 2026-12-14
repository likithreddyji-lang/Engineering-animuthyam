package Arrays;

public class problem11 {
    public static void main(String[] args) {
        //index of key value
        int[] arr={5,8,2};
        int key=8;
        for(int i=0;i<arr.length;i++){
            int temp=arr[i];
            if(temp==key){
                System.out.println(i);
            }
        }
    }
}
