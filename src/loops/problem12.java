package loops;

public class problem12 {
    public static void main(String[] args) {
        // given number is perfect number or not
        //aa number factors add chste aa number ee vaste adhi perfect
        //logic dont add that number also when finding the factors
        int n=496;
        int temp=n;
        int num=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                num+=i;
                System.out.println(i);

            }
        }
        if(num==temp){
            System.out.println("it is a perfect number");
        }else{
            System.out.println("not a perfect number");
        }
    }
}
