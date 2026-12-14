package loops;

public class problem20 {
    public static void main(String[] args) {
        //in a given number even number sum and product
        int n=47878479;
        int evensum=0;
        int product=1;
        while(n>0){
            int rem=n%10;
            if(rem%2==0){
                evensum+=rem;
                product*=rem;
            }
            n=n/10;
        }
        System.out.println(evensum);
        System.out.println(product);
    }
}
