package Arrays;

public class problem22 {
    public static void main(String[] args) {
        //left rotate an array
        //left rotate cheyali ante temp varible lo first value store cheyali
        //1 di kavli ga untadi so okko value mundu danili pettali
        //then tenpmp ni last lo pettali
        int arr[]={1,2,3,4};
        int temp=arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;
        for(int k=0;k<arr.length;k++){
            System.out.println(arr[k]);
        }
    }
}
