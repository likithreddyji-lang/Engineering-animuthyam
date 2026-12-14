package loops;

import java.util.Scanner;

public class problem26 {
    public static void main(String[] args) {
        //amstrong number
        //here manam varibles constant change untai see thse and store varibles in one place
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int count=0;
        while(n>0){
            count++;
            n=n/10;
        }
        int sum=0;
        int original=temp;
        while(temp>0){
            int rem=temp%10;
            int power=1;
            for(int i=1;i<=count;i++){
                power=power*rem;
            }
            sum=sum+power;
            temp=temp/10;
        }
        System.out.println(sum);
        if(original==sum){
            System.out.println("it is a amstrong number");
        }else{
            System.out.println("not an amstrong number");
        }
    }
}
