package loops;

import java.util.Scanner;

public class problem5 {
    public static void main(String[] args) {
        //multiplication table of any number
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(n+"*"+i+"="+(n*i));
        }
    }
}
