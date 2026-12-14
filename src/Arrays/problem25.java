package Arrays;

public class problem25 {
    public static void main(String[] args) {
        //move zeros to the end
        int arr[]={0,1,0,2};
        int n=arr.length;
        System.out.println(n);
        int nz=arr[0];
        int z=arr[0];
        while(arr[nz]<n){
            if(arr[nz]!=0){
                int temp=arr[nz];
                arr[nz]=arr[z];
                arr[z]=temp;
            }
            nz++;
            z++;

        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
