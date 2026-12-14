package loops;

public class problem33 {
    public static void main(String[] args) {
        int n=783882;
        int temp=n;
        int sum=0;
        //first and last digit in anumber
        int lastDigit=n%10;
        sum=sum+lastDigit;
        System.out.println(lastDigit);
        //first difit
        int firstDigit=0;
        int previous=0;
        while(temp>0){
            if(temp>=10){
                previous+=temp;
            }else{
                firstDigit=temp;
                sum=sum+firstDigit;

            }
            temp=temp/10;

        }
        System.out.println(sum);
        //sum of first and last digit
        System.out.println(firstDigit);
    }
}
