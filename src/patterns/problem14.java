package patterns;

public class problem14 {
    public static void main(String[] args) {
        int n=6;
        int m=n;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int k=2*m-2;k>=0;k--){
                if(i==0||i==n-1||k==2*m-2||k==0){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            m--;
            System.out.println();

        }
    }
}
