package Array;

import java.util.Arrays;
import java.util.Scanner;

public class IndexTakSum {
    public static int[] sum(int [] arr,int a) {

        for(int i=1;i<=a;i++){
            arr[i]=arr[i]+arr[i-1];
        }
        System.out.println(arr[a]);
        return arr;
    }
    public static void main(String[] args) {
        int [] arr={2,5,6,1,3};
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sum(arr,n);
    }
}
