package loops;

public class problem6 {
    public static void main(String[] args) {
        //sum of odd numbers
        int n=10;
        int sum=0;
        for(int i=1;i<=n;i++){
            if(i%2!=0){
                sum=sum+i;

            }
        }
        System.out.println(sum);
    }
}
