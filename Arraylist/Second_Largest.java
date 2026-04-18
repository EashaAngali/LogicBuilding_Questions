package Arraylist;

import java.util.ArrayList;


import static java.lang.Integer.MIN_VALUE;
//solved through chatgpt
public class Second_Largest {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(100);
        list.add(50);
        list.add(100);
        list.add(90);
        list.add(20);
        list.add(60);

        int max = MIN_VALUE;
        int smax=MIN_VALUE;
        //maximum
        for (int i = 0; i < list.size(); i++) {
            int num=list.get(i);
            if (max < num) {
                smax=max;
                max = num;
            }
             else if (smax<num && num<max ) {
                smax=num;
            }

        }

        System.out.println("The maximum value in arrayList is" + max);
        System.out.println("The maximum value in arrayList is" + smax);
    }
}