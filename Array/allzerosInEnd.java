package Array;

public class allzerosInEnd {
    public static void swap(int arr[], int i , int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int [] arr={1,0,2,0,3,0,4};
       int i=0,j=arr.length-1;
       while(i<j){
           if(arr[i]==0 && arr[j]>0){
               swap(arr,i,j);
               i++;
               j--;
           }
           if(arr[i]>0) i++;
           if(arr[j]==0) j--;
       }

        int count = 0;
        for(int val : arr){
            if(val != 0) count++;
        }

       for(int k=0;k<count;k++){
           for(int l=k+1;l<count;l++){
               if(arr[l]<arr[k]){
                   swap(arr,k,l);
               }
           }
       }
       for (int m : arr){
           System.out.print(m + " ");
       }

    }
}
