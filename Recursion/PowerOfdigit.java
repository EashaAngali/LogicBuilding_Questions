package Recursion;
//not effective method because of time complexity O(q)
public class PowerOfdigit {
    static int pod(int p, int q){
        if(q==0) return 1;
        return pod(p,q-1)*p;
    }
    // effective code because it contain O(logq)
    static int pow1(int p,int q){
        if (q==0) return 1;
        int smallpod=pow1(p,(q/2));
        if(q%2==0){
            return smallpod*smallpod;
        }
        return smallpod*smallpod*p;
    }
    public static void main(String[] args) {
        System.out.println(pow1(2,4));
    }
}
