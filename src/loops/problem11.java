package loops;

public class problem11 {
    public static void main(String[] args) {
        //fibanocii series
        int n=10;
        int a=0;
        int b=1;
        if(n==1){
            System.out.println(a);
        }
        if(n==2){
            System.out.println(a+" "+b);
        }else{
            System.out.print(a+" "+b+" ");
            while(n>2){
                int fibanocii=a+b;
                System.out.print(fibanocii+" ");
                a=b;
                b=fibanocii;
                n--;
            }

        }
    }
}
