package Recursion;

public class RemoveVowel {
    static String Rvowel(String st,int idx){
        int n=st.length();
        if(idx==n) return "";

        char ch=st.charAt(idx);
        if(ch!='a'&& ch!='e'&& ch!='i'&& ch!='o'&& ch!='u'){
           return ch+Rvowel(st,idx+1);
        }
       return Rvowel(st,idx+1);
    }
    public static void main(String[] args) {
     String st="easha";
        System.out.println(  Rvowel(st,0));
    }
}
