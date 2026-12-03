package Basices;

public class problem11 {
    public static void main(String[] args) {
        String s="programming";
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='m'){
                count++;
            }
        }
        System.out.println(count);
    }
}
