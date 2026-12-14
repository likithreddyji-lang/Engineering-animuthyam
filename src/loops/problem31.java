package loops;

public class problem31 {
    public static void main(String[] args) {
        //second grartest number
        int n=68389993;
        int temp=n;
        int max=0;
        while(n>0){
            int rem=n%10;
            if(rem>max){
                max=rem;
            }
            n=n/10;
        }
        int max2=0;
        while(temp>0){
            int rem=temp%10;
            if(rem!=max&&rem>max2){
                max2=rem;
            }
            temp=temp/10;
        }
        System.out.println(max2);

    }
}
