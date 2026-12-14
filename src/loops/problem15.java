package loops;

public class problem15 {
    public static void main(String[] args) {
        //factorial of every number in a given number
        int n=567896;
        while(n>0){
            int rem=n%10;
            int fact=1;
            for(int i=2;i<=rem;i++){
                fact=fact*i;
            }
            System.out.println("factorial of"+rem+"is :"+fact);
            n=n/10;
        }
    }
}
