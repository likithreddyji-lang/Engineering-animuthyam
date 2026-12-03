package Basices;

public class Problem12 {
    public static void main(String[] args) {
        String s="banana";
        String newStr="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch!='a'){
                newStr=newStr+ch;

            }
        }
        System.out.println(newStr);
    }
}
