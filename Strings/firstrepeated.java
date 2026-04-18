package Strings;

public class firstrepeated {
    public static char nonrepeatingchar(String s){
        int n=s.length();
        int [] freq=new int[26];
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int ind=ch-'a';
            freq[ind]++;
        }
        

        for (int i=0;i<26;i++){
            char ch = s.charAt(i);
            int ind = ch - 'a';
            if(freq[ind]==1){
                return ch;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
     String s="cab";
        char nonrepeatingchar = nonrepeatingchar(s);
        System.out.println( nonrepeatingchar);
    }

}
