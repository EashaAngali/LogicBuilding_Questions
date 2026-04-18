package Recursion;

public class RemoveString {
    static void remove(String st, int idx){
        String ans="";
        if(idx==st.length()) return;
        if(st.charAt(idx)!='a'){
            ans+=st.charAt(idx);
        }
        System.out.println(ans);
        remove(st,idx+1);

    }
    public static void main(String[] args) {
        String st="dbcax";
       remove(st,0);
    }
}
