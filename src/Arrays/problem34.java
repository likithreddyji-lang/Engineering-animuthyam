package Arrays;

public class problem34 {
    public static void main(String[] args) {
        //checking 2 arrays are equal are not
        int arr[]={1,2};
        int arr1[]={1,2};
        if(arr.length!=arr1.length){
            System.out.println("false");
        }
        boolean equal=true;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=arr1[i]){
                equal=false;
            }
        }
        if(true){
            System.out.println("2 arrays are equal");
        }else{
            System.out.println("2 arrays are not equal");
        }
    }
}
