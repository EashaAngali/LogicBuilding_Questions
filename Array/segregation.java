package Array;
import java.util.Arrays;
public class segregation {
    public static void main(String[] args) {
        int [] arr = {0,0,1,1,0};
        for(int i=0;i< arr.length;i++){
           Arrays.sort(arr);
        }
        for(int ele : arr){
            System.out.println(ele);
        }
    }
}
