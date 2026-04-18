package Recursion;

public class TowerOfHanoi {
    static void TowerOfHanoi(int n, String A,String B,String C){
        if(n==1) {
            System.out.println(A+"->"+C);
            return;
        }
        TowerOfHanoi(n-1,A,C,B);
        System.out.println(A+"->"+C);
        TowerOfHanoi(n-1,B,A,C);
    }
    public static void main(String[] args) {
        TowerOfHanoi(3,"A","B","C");
    }
}
