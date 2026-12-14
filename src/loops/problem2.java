package loops;

public class problem2 {
    public static void main(String[] args) {
        //factorial of a number
        int n=5;
        int fact=1;
        for(int i=2;i<=n;i++){
            fact=fact*i;
        }
        System.out.println(fact);
    }
}
