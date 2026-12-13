package patterns;

public class problem15 {
    public static void main(String[] args) {
        int n=6;
        int m=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int k=0;k<2*m-1;k++){
                if(i==n-1||i==0||k==0||k==2*m-2){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            m++;
        }
        int p=6;
        int q=n;
        for(int i=0;i<p;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int k=2*q-2;k>=0;k--){
                if(i==0||i==n-1||k==2*q-2||k==0){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            q--;
            System.out.println();

        }
    }
}
