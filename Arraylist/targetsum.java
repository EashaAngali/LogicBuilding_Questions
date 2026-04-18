package Arraylist;

import java.util.ArrayList;

public class targetsum {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(7);
        list.add(8);
        list.add(1);
        System.out.println(list);
        int target=9;
        boolean found=false;
        for(int i=0;i<list.size()-1;i++){
            int j=i+1;
                if(list.get(i)+list.get(j)==target){
                    found=true;
                    System.out.println(list.get(i)+","+list.get(j));


            }
        }
        if(!found) System.out.println("Pair not Exist");
    }
}
