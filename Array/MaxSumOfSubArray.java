package Array;

public class MaxSumOfSubArray {
    public static void main(String[] args) {
        int [] arr={-2,-3,4,-1,-2,1,5,-3};
        int max=Integer.MIN_VALUE;
        int sum=0;
        int n=arr.length;
        int isum=0,jsum=0;
        int [] pref= new int[n];
        pref[0]=arr[0];
        for(int i=1;i<n;i++){
            pref[i]=arr[i]+pref[i-1];
        }
        for(int i=1;i<n;i++){
            for(int j=n-1;j>1;j--){
                if(i==0){
                    sum=pref[j];
                }
                else{
                    sum=pref[j]-pref[i-1];

                }

                if(sum>max){
                   max= sum;
                    isum=i;
                    jsum=j;

                    }
                }
            }
        System.out.println("Maximum Subarray Sum = " + max);
        System.out.print("Subarray = ");
        for (int k = isum; k <= jsum; k++) {
            System.out.print(arr[k] + " ");
        }

    }
}
