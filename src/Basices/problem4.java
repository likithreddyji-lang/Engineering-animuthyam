package Basices;

public class problem4 {
    public static void main(String[] args) {
        int []numbers={3,2,1,5,7,8,1,4,1,2,1,4,6};
        //numbers divisible by 3 0r 2 here
        //concepts here:modules,AND (&&) ,OR(||)
        //evi logical operators vunna condition lo okkati true vunna chalu ante ||
        //vunna conditions lo anni condition true kavali ante &&
        //renditine kalipi kuda vadachuu..
        int count=0;
        for(int i=0;i<numbers.length;i++){
            int temp=numbers[i];
            if(temp%3==0|| temp%2==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
