package Basices;

public class problem17 {
    public static void main(String[] args) {
        //count no of odd numbers in a digit
        int n=71845;
        int count=0;
        while(n>0){
            int rem=n%10;
            if(rem%2!=0){
                count++;
            }
            n=n/10;
        }
        System.out.println(count);
    }
}
