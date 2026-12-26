package Arrays;

public class problem30 {
    public static void main(String[] args) {
        //replace negative number with 0
        int arr[]={3,-1,4,-5};
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                arr[i]=j;
            }

        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
