package Array;

public class SortedArrayOfSquars {
    public static void main(String[] args) {
        int [] arr= {-10,-5,1,2,4};
        int n= arr.length;
        int [] ans= new int[n];

        for(int i=0;i<n;i++){
            ans[i]=arr[i]*arr[i];
        }
        System.out.println("Original Array");
        for(int i : arr){
            System.out.print(i+ " ");
        }
        System.out.println();
        for(int i=0;i<n-1;i++){
           int j=i+1;
               if (ans[j] < ans[i]) {
                   int temp = ans[i];
                   ans[i] = ans[j];
                   ans[j] = temp;

           }
        }
        System.out.println("Sqaured Array");
        for(int i : ans){
            System.out.print(i+ " ");
        }
    }
}
