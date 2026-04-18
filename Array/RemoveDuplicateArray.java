package Array;

public class RemoveDuplicateArray {
    public static void main(String[] args) {
        int arr3 []={1,2,2,3,4,4,5};
        int o=arr3.length;
        for(int i=0;i<o;i++){
            for(int j=i+1;j<o;j++){
                if(arr3[i]==arr3[j]){
                    for(int k=j;k<o-1;k++){
                        arr3[k]=arr3[k+1];
                    }
                    o--;
                    j--;
                }
            }
        }
        for(int i=0;i<o;i++){
            System.out.print(arr3[i]+" ");
        }
    }
}
