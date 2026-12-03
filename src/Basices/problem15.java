package Basices;

public class problem15 {
    public static void main(String[] args) {
        String s1="coding";
        String s2="coding";
        if(s1.length()!=s2.length()) {
            System.out.println("not identical Strings");
        }
        boolean strings=true;
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            char ch2=s2.charAt(i);
            if(ch!=ch2){
                strings=false;
            }
        }
        if(true){
            System.out.println("identical Strings");
        }
    }
}
