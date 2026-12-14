package loops;

public class problem1 {
    public static void main(String[] args) {
        //even and odd numbers
        int n=10;
        for(int i=1;i<=n;i++){
            if(i%2==0){
                System.out.println("even numbers are :"+ i);
            }else{
                System.out.println("odd numbers are :"+ i);
            }
        }
    }
}
