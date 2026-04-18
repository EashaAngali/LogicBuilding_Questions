package Array;

public class missingarray {
    public static void main(String[] args) {
        int [] arr={1,2,4,5};
         int n=arr.length+1;
         int Arraysum=0;
         int sum= n*(n+1)/2;
           for(int ele : arr){
               Arraysum+=ele;

        }
          int ans=sum-Arraysum;
        System.out.println(ans);
    }


}
