package Arraylist;
import java.util.ArrayList;
import java.util.Collections;

public class k {
    public static void main(String[] args) {
      ArrayList<Integer> list= new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);

        int i = list.lastIndexOf(5);
        System.out.println(i);

        boolean b = list.isEmpty();
        System.out.println(b);

        list.remove(3);
        System.out.println(list);

        boolean b1=list.contains(5);
        System.out.println(b1);


    }
}
