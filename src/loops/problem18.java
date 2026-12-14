package loops;

public class problem18 {
    public static void main(String[] args) {
        //product of each digit in agiven number
        int n=15649;
        int prod=1;
        while(n>0){
            int rem=n%10;
            prod=prod*rem;
            n=n/10;

        }
        System.out.println(prod);
    }
}
