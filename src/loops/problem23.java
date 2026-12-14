package loops;

public class problem23 {
    public static void main(String[] args) {
        //prime didits in a given number
        int num=4768388;
        while(num>0){
            int rem=num%10;
            int count=0;
            for(int i=1;i<=rem;i++){
                if(rem%i==0){
                    count++;
                }
            }
            if(count<=2){
                System.out.println(rem);
            }
            num=num/10;

        }
    }
}
