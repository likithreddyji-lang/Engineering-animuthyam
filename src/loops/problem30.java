package loops;

public class problem30 {
    public static void main(String[] args) {
        //averages in anumber
        int n=83878944;
        int temp=n;
        int count=0;
        while(temp>0){
            count++;
            temp=temp/10;
        }
        int avg=0;
        float finalAvg=0.0f;
        while(n>0){
            int rem=n%10;
             avg= avg+rem;
             n=n/10;

        }
        finalAvg=(float) avg/count;
        System.out.println(finalAvg);


    }
}
