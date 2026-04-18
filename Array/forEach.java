package Array;

public class forEach {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5};
        for(int ele : arr){
            arr[ele]*=2;
        }
        for(int ele : arr){
            System.out.println(ele);
        }
    }
}
