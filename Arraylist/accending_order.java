package Arraylist;

import java.util.ArrayList;

public class accending_order {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(100);
        list.add(50);
        list.add(30);
        list.add(90);
        list.add(20);
        list.add(60);
        System.out.println(list);
        for(Integer i=0;i<list.size();i++){
            for(Integer j=0;j<list.size();j++){
                if(list.get(j)>list.get(i)){
                    Integer temp= list.get(i);
                    list.set(i, list.get(j));
                    list.set(j,temp);
                }
            }
        }
        System.out.println("The Assending order of ArrayList"+list);

        for(Integer i=0;i<list.size();i++){
            for(Integer j=0;j<list.size();j++){
                if(list.get(j)<list.get(i)){
                    Integer temp= list.get(i);
                    list.set(i, list.get(j));
                    list.set(j,temp);
                }
            }
        }
        System.out.println("The Dessending order of ArrayList"+list);

    }
}
