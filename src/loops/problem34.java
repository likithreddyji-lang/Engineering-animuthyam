package loops;

public class problem34 {
    public static void main(String[] args) {
        //0-100,-100--1,1,2,48..1024
        for(int i=100;i<=0;i--){
            System.out.println(i);
        }
        for(int i=0;i<=100;i++){
            System.out.println(i);
        }
        for(int i=-100;i<=-1;i++){
            System.out.println(i);
        }
        for(int i=-1;i<=-100;i--){
            System.out.println(i);
        }
        for(int i=1;i<=1024;i=i*2){
            System.out.println(i);
        }
    }
}
