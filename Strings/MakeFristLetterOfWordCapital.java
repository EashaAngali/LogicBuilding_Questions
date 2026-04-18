package Strings;

public class MakeFristLetterOfWordCapital {
    public static void main(String[] args) {
        String str="i love java";
        String gtr="";

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);

            if(i==0||str.charAt(i-1)==' ') {
                    if (ch >= 'a' && ch <= 'z') {
                        gtr += (char) (ch - 32);
                    }
            }
            else{
                gtr+=ch;
            }
        }

        System.out.println(gtr);
    }
}
