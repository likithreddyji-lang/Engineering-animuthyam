package Basices;

public class problem14 {
    public static void main(String[] args) {
        String s="sucsess";
        int ans=0;
        for(int i=0;i<s.length()-1;i++){
            char ch=s.charAt(i);
            int count=1;
            for(int j=i+1;j<s.length();j++){
                if(ch==s.charAt(j)){
                    count++;
                }
                ans=Math.max(ans,count);
            }
        }
        System.out.println(ans);

    }
}
