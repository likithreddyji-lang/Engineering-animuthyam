package patterns;

public class problem9 {
    public static void main(String[] args) {
        int n=5;
        int m=n;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int k=2*m-2;k>=0;k--){
                System.out.print("*");
            }
            m--;
            System.out.println();

        }
    }
}
