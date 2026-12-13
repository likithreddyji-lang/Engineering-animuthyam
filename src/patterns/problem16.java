package patterns;

public class problem16 {
    public static void main(String[] args) {
        int n=6;
        int m=1;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int k=0;k<2*m-1;k++){
                if(k==0||k==2*m-2){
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
        for(int i=0;i<p-1;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int k=2*q-2;k>=0;k--){
                if(k==2*q-2||k==0){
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
