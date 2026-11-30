package Basices;

public class problem5 {
    public static void main(String[] args) {
        String name="likith";
        String revName=" ";
        //concept -charAt so ee strings use chesinapudu okka letter kavali ante use charAt
        //syntax string name.charAt()
        //loop reverse starts from last index to 1 index
        for(int i=name.length()-1;i>=0;i--){
            revName+=name.charAt(i);

        }
        System.out.println(revName);
    }
}
