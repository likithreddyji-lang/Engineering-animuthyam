package Basices;

public class problem16 {
    public static void main(String[] args) {
        //count no of digits in a number
        int n=71845;
        int count=0;
        while(n>0){
            count++;
            n=n/10;

        }
        System.out.println(count);
    }
}
