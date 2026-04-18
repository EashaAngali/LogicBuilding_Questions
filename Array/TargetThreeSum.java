package Array;

public class TargetThreeSum {
    public static void main(String[] args) {
        int [] arr={1,4,5,6,3};
        int target=12;
        boolean found=false;
        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr.length-1; j++) {
                int k = j+1;
                if (arr[i] + arr[j] + arr[k] == target) {
                    System.out.println(arr[i] + "," + arr[j] + "," + arr[k]);
                    found = true;
                }
            }
        }
        if(!found) System.out.println("Pair not Exist");
    }
}
