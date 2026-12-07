package Basices;

public class problem18 {
    public static void main(String[] args) {
        //reverse a number
        int n=71845;
        int rev=0;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        System.out.println(rev);
    }
}
