package Arraylist;

import java.util.ArrayList;
import java.util.Objects;

public class remove_duplicate {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(100);
        list.add(50);
        list.add(30);
        list.add(30);
        list.add(20);
        list.add(20);
        System.out.println("ArrayList before removal of Duplicate Element");
        System.out.println(list);

        for(int i = 0; i<list.size(); i++){
            int j=i+1;
                if(Objects.equals(list.get(j), list.get(i))){
                    list.remove(list.get(i));
                }

        }
        System.out.println("ArrayList After removal of Duplicate Element");
        System.out.println(list);

    }
}
