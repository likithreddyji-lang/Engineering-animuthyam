package loops;

public class problem9 {
    public static void main(String[] args) {
        //factorial of evey number from 1 to n
        int n=10;
        for(int i=1;i<=n;i++){
            int fact=1;
            for(int j=1;j<=i;j++){
                fact=fact*j;
            }
            System.out.println("factorial of"+i+" is :"+ fact);
        }
    }
}
