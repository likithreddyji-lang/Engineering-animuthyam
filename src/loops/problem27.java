package loops;

public class problem27 {
    public static void main(String[] args) {
        //largest in a given number
        int n=83477932;
        int largest=0;
        while(n>0){
            int rem=n%10;
            if(rem>largest){
                largest=rem;
            }
            n=n/10;
        }
        System.out.println(largest);

    }
}
