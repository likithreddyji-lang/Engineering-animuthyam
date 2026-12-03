package Basices;

public class problem13 {
    public static void main(String[] args) {
        String s="JAVA";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int index=i;
            System.out.println("index "+index+":"+ch);
        }
    }
}
