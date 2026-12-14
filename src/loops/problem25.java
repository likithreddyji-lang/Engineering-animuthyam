package loops;

public class problem25 {
    public static void main(String[] args) {
        //factorial sum of each number
        int n=63618781;
        int sum=0;
        while(n>0){
            int rem=n%10;
            int fact=1;
            for(int i=2;i<=rem;i++){
                fact=fact*i;

            }
            sum=sum+fact;
            n=n/10;
        }
        System.out.println(sum);

    }
}
