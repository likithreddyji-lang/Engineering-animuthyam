package Arrays;

public class problem12 {
    public static void main(String[] args) {
        //how many times a number repeadted
        int []arr={1,2,1,3,1};
        int count=0;
       for(int i=0;i<arr.length-1;i++){
           for(int j=i+1;j<arr.length;j++){
               if(arr[i]==arr[j]){
                   count++;
               }

           }

       }
        System.out.println(count);
    }
}
