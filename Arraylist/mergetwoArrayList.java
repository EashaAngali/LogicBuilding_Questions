package Arraylist;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Collections;

public class mergetwoArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(100);
        list.add(50);
        list.add(80);
        list.add(90);
        list.add(20);
        list.add(60);
        System.out.println(list);
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);
        l1.add(50);
        l1.add(60);
        l1.add(70);
        System.out.println(l1);
        ArrayList<Integer> l2 = new ArrayList<>();
        l2.addAll(list);
        l2.addAll(l1);
        System.out.println(l2);
        for(int i = 0; i<l2.size(); i++){
            for(int j = i+1; j<l2.size(); j++){
                if(Objects.equals(l2.get(j), l2.get(i))){
                    l2.remove(l2.get(i));
                }
            }
        }
        Collections.sort(l2);
        System.out.println(l2);

    }
}
