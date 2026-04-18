package Arraylist;

import java.util.ArrayList;

import static java.lang.Integer.MAX_VALUE;
import static java.lang.Integer.MIN_VALUE;


public class Max {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(100);
        list.add(50);
        list.add(30);
        list.add(90);
        list.add(20);
        list.add(60);

        Integer max= MIN_VALUE;
        Integer min=MAX_VALUE;
        //maximum
        for(Integer i=0;i<list.size();i++){
            if (max<list.get(i)) {
                max = list.get(i);
            }
        }

        System.out.println("The maximum value in arrayList is"+max);
         //minmum
        for(Integer j=0;j<list.size();j++){
            if (min>list.get(j)) {
                min = list.get(j);
            }
        }

        System.out.println("The minimum value in arrayList is"+min);
    }

}
