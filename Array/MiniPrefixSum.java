package Array;

public class MiniPrefixSum {

    public static int[] sum(int [] arr) {
         int n=arr.length;
        int min=Integer.MAX_VALUE;
        for(int i=1;i<n;i++){
            arr[i]=arr[i]+arr[i-1];
            if(arr[i-1]<min){
                min=arr[i-1];
            }
        }
        System.out.println(min);
        return arr;
    }
    public static void main(String[] args) {
        int [] arr={1,2,3,-2,5};
       sum(arr);

    }
}
