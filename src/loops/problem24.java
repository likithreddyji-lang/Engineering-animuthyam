package loops;

public class problem24 {
    public static void main(String[] args) {
        //sum of prime numbers in a number
        int n=579588982;
        int sum=0;
        while(n>0){
            int rem=n%10;
            int count=0;
            for(int i=1;i<=rem;i++){
                if(rem%i==0){
                    count++;
                }
            }
            if(count<=2){
                sum=sum+rem;

            }
            n=n/10;
        }
        System.out.println(sum);
    }
}
