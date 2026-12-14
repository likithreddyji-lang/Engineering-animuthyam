package loops;

public class problem17 {
    public static void main(String[] args) {
        //sum of each digit in a number
        int n=25674;
        int sum=0;
        while(n>0){
            int rem=n%10;
            sum+=rem;
            n=n/10;
        }
        System.out.println(sum);
    }
}
