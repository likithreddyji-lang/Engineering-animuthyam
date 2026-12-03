package Basices;

public class problem10 {
    public static void main(String[] args) {
        int arr[]={5,8,10,11,50,15,20,25};
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }

        }
        System.out.println(max);

    }


}
