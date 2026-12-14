package loops;

public class problem16 {
    public static void main(String[] args) {
        //in a given number check each number is prime or not
        //to check a number is prime it has only 2 factors 1 and itself
        //so if we got more than 2 factors it is not prime
        int n=456786;
        while(n>0){
            int rem=n%10;
            int count=0;
            for(int i=1;i<=rem;i++){
                if(rem%i==0){
                    count++;
                }
            }
            if(count>2){
                System.out.println(rem+" not a prime number");
            }else{
                System.out.println(rem +" is a prime number");
            }
            n=n/10;
        }
    }
}
