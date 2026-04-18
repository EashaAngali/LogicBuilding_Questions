package Recursion;

public class IntToString {
    static String conversion(int dig,String []kp){
        int s=dig%10;
        int q=dig/10;
        if(q==0) return (kp[s]);
        return conversion(q, kp)+" "+kp[s];
    }
    public static void main(String[] args) {
             int dig=2019;
             String[] kp ={"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
             System.out.println(conversion(dig,kp));
    }
}
