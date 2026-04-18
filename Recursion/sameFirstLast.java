package Recursion;

public class sameFirstLast {
    static void subString(String s,String currAns) {
       if(s.isEmpty()){
           if (!currAns.isEmpty()) {
            int i = 0, j = currAns.length() - 1;
            if (currAns.charAt(i) == currAns.charAt(j)) {
                System.out.print(currAns+" ");
            }
        }
        return;
    }
        char currchar = s.charAt(0);
        String remString=s.substring(1);
        subString(remString,currAns+currchar);
        subString(remString,currAns);
    }
    public static void main(String[] args) {
     String s="aba";
     subString(s,"");
    }
}
