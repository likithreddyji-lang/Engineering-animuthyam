package Basices;

public class problem3 {
    public static void main(String[] args) {
        int []numbers={6,5,4,3};
        //how many divisible by 3
        //concept:modules
        //modules ante edina numbers division perform chesthe remainder ni modules antam
        //ekkada 3 tho numbers division or % perform cheste rem 0 vaste adi divisble by 3
        int count=0;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]%3==0) {
                count++;
            }
        }
        System.out.println(count);
    }
}
