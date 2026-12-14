package loops;

public class problem29 {
    public static void main(String[] args) {
        //difference of even sum and odd sum in a number
        int n=847974979;
        int difference=0;
        int even=0;
        int odd=0;
        while(n>0){
            int rem=n%10;
            if (rem%2==0){
                even=even+rem;
            }else{
                odd=odd+rem;
            }
            n=n/10;
        }
        difference=even-odd;
        System.out.println(difference);

    }
}
