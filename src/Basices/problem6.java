package Basices;

public class problem6 {
    public static void main(String[] args) {
        String name="abba";
        //palindrome echina string reverse chesina string equals unte palindrome
        boolean palindrome=false;
        String rev="";//ee kali varible tesukunapudu dont take like " " bcz revers lo " "abba ela
        //print avtadi
        for(int i=name.length()-1;i>=0;i--){
            rev+=name.charAt(i);
        }
        System.out.println(rev);
        if(rev.equals(name)){
            palindrome=true;
            System.out.println("it is a palindrome");
        }
        System.out.println(palindrome);
        System.out.println("not a palindrome");
    }
}
