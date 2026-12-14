package loops;

public class problem28 {
    public static void main(String[] args) {
        //smallest in a given number
        int n=48246262;
        int smallest=9;
        while(n>0){
            int rem=n%10;
            if(rem<smallest){
                smallest=rem;
            }
            n=n/10;
        }
        System.out.println(smallest);
    }
}
