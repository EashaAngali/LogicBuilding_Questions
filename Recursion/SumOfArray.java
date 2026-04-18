package Recursion;

public class SumOfArray {
    static int SOA(int [] arr, int idx){
        if(idx== arr.length-1)  return arr[idx];
        return SOA(arr, idx+1)+arr[idx];
    }
    public static void main(String[] args) {
        int [ ] arr ={2,3,5,20,1};
        System.out.println(SOA(arr,0));
    }
}
