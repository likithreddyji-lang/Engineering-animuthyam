package loops;

public class problem14 {
    public static void main(String[] args) {
        int n=154678;
        int count=0;
        while(n>0){
            count++;
            n=n/10;

        }
        System.out.println(count);
    }
}
