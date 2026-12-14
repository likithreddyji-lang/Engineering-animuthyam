package loops;

public class problem19 {
    public static void main(String[] args) {
        //sum of odd digits in a number
        //product of odd digits in a number
        int n=46757865;
        int sum=0;
        int prod=1;
        while(n>0){
            int rem=n%10;
            if(rem%2!=0){
                sum=sum+rem;
                prod*=rem;

            }
            n=n/10;
        }
        System.out.println(sum);
        System.out.println(prod);
    }
}
