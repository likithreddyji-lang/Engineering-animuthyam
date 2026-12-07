package Basices;

public class problem22 {
    public static void main(String[] args) {
        //this problem chala loop hole unnai ante n value after count 0 avtadi
        //so we dont deep on n entire problem value keep changes
        //so we have to store our number in somwhere to compare everytime

        int n=153;
        int original=n;
        int temp=n;
        int count=0;
        while(n>0){
            count++;
            n=n/10;
        }
        int sum=0;
        while(temp>0){
            int rem=temp%10;
            int power=1;
            for(int i=0;i<count;i++){
                power=power*rem;

            }
             sum=sum+power;
            temp=temp/10;
        }
        System.out.println(sum);
        if(original==sum){
            System.out.println("it is amstrong");

        }else{
            System.out.println("not an amstrong");
        }
    }
}
