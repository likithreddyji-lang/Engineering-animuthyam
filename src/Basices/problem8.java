package Basices;

public class problem8 {
    //void function no return type
    public static void fun(){
        System.out.print("likith");
        System.out.print("reddy");
        System.out.println();
    }
    //no return type with parametrs
    public static void fun1(int n,String name){
        for(int i=0;i<n;i++){
            System.out.println(name);
        }
    }
    //return type with parameters
    public static int sum(int a,int b,int c){
        int add=a+b+c;
        return add;
    }
    //array return
    public static int[] numbers(){
        int arr[]={2,3,4,5,6};
        return arr;

    }
    public static void main(String[] args) {
        fun();
        fun1(5,"likith");
        int sum1=sum(10,12,13);
        System.out.println(sum1);
        int[]numbers1=numbers();
        for(int i=0;i<numbers1.length;i++){
            System.out.println(numbers1[i]);
        }

    }
}
