package Recursion;

public class IsSorted {
    static boolean isSorted(int [] arr, int idx){
        if(idx==arr.length-1){
            return true;
        }
        boolean SmallAns=isSorted(arr, idx+1);
        if(arr[idx]<arr[idx+1]){
           return SmallAns;
        }
        return false;
    }
    public static void main(String[] args) {
        int [] arr={5,2,3,4};
        if( isSorted(arr,0)){
            System.out.println("yes");
        }else {
            System.out.println("No");
        }
    }
}
