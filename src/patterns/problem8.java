package patterns;

public class problem8 {
    public static void main(String[] args) {
        int n=5;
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
