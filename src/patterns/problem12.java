package patterns;

public class problem12 {
    public static void main(String[] args) {
        int p = 6;
        int Q = p;
        for (int i = 0; i < p; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int k = 2 * Q - 2; k >= 0; k--) {
                System.out.print("*");
            }
            Q--;
            System.out.println();
        }

        int n=6;
        int m=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int k=0;k<2*m-1;k++){
                System.out.print("*");
            }
            m++;
            System.out.println();
        }
    }
}
