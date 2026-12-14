package loops;

public class problem10 {
    public static void main(String[] args) {
        //printing whose sum is equal to target
        int target=30;
        int count=0;
        for(int i=1;i<target;i++){
            for(int j=i+1;j<=target;j++){
                if(i+j==target){
                    System.out.println("good pairs are :"+i+","+j);
                    count++;
                }
            }

        }
        System.out.println(count);
    }
}
