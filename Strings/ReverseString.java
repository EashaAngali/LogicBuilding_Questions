package Strings;

public class ReverseString {
    public static void main(String[] args) {
        String str = "I Love Java";
        String rev = "";
        int n=str.length();
        for(int i=n-1;i>=0;i--){
             rev += str.charAt(i);
        }
        System.out.println(rev);
    }
}
