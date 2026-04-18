package Array;

public class ArrayManuplation {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,3,2,1};
        for(int i=0;i< arr.length-1;i++){
            for(int j=i+1;j< arr.length;j++) {
                if ( arr[i] == arr[j]) {
                    arr[i] = -1;
                    arr[j] = -1;
                }
            }
        }
        int ans=-1;
        for (int i : arr) {
            if (i > 0) {
                ans = i;
            }

        }
        System.out.println(ans);
    }
}
