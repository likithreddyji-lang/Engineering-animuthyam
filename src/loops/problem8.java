package loops;

import java.util.Scanner;

public class problem8 {
    public static void main(String[] args) {
        //factors of any number
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
