package loops;

public class problem32 {
    public static void main(String[] args) {
        //second smallest in a number
        int n=842747;
        int temp=n;
        int smallest=9;
        while(n>0){
            int rem=n%10;
            if(rem<smallest){
                smallest=rem;
            }
            n=n/10;
        }
        int secondSmallest=9;
        while(temp>0){
            int rem=temp%10;
            if(rem<secondSmallest&&rem!=smallest){
                secondSmallest=rem;

            }
            temp=temp/10;
        }
        System.out.println(secondSmallest);
    }
}
