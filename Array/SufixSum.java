package Array;

import java.util.Arrays;

public class SufixSum {
    public static void sum(int [] arr){
        int n=arr.length;
         for(int i=n-2;i>=0;i--){
             arr[i]=arr[i]+arr[i+1];
         }
    }
    public static void main(String[] args) {
        int [] arr={2,5,6,1,3};
        sum(arr);
            System.out.println(Arrays.toString(arr));
    }
}
