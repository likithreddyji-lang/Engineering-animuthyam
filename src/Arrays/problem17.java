package Arrays;

public class problem17 {
    public static void main(String[] args) {
        int arr[]={1,2,5};
        //boolean data type vadatam chala use elanti sutuation lo bcz print cheste eveytime vastadi
        //so okka sari arr[i>arr[j]aina value false chestam
        boolean sorted=true;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    sorted=false;
                }
            }
        }
        System.out.println(sorted);
    }
}
