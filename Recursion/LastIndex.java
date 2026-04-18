package Recursion;

public class LastIndex {
    static int Allindices(int [] arr, int target, int idx){

        if(idx>= arr.length) return -1;


       int last= Allindices(arr, target, idx+1);
        if(last!=-1){
            return last;
        }
        if(arr[idx]==target){
            return idx;
        }
       return -1;

    }

    public static void main(String[] args) {
        int [] arr={2,2,3,9};
        int target=2;
        System.out.println(Allindices(arr,target,0));
    }
}
