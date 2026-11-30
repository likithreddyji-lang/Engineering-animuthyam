package Basices;

public class problem7 {
    public static void main(String[] args) {
        String name="aba";
        boolean palindrome=true;
        //2 way to check palindrome
        //1 and last element ni check cheyadam
        int n=name.length();
        for(int i=0;i<n/2;i++){
            if(name.charAt(i)!=name.charAt(n-i-1)){
                palindrome=false;
                break;
            }
        }
        if(palindrome){
            System.out.println(name +" is a palindrome");
        }else{
            System.out.println("not a palindrome");
        }
    }
}
