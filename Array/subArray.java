package Array;

public class subArray {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 7, 5};
        int n = arr.length;
        int target = 13;

        int i = 0, j = 0, sum = 0;

        while (j < n) {
            sum += arr[j];   // window expand karo

            while (sum > target && i <= j) {
                sum -= arr[i];  // window shrink karo
                i++;
            }

            if (sum == target) {
                System.out.println("Subarray from " + i + " to " + j);
                break;
            }
            j++;
        }
    }
}
