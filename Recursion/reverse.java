package Recursion;

public class reverse {
    public static void main(String[] args) {
        int n=2456;
        reverseno(n);
    }
    public static void reverseno(int n){
        if(n==0) return;
        int a=n%10;
        System.out.print(a);
        reverseno(n/10);
    }
}
