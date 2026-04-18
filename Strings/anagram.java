package Strings;

import java.util.Locale;

public class anagram {
    static void sort(StringBuilder str){
        for(int i=0;i<str.length();i++){
            for(int j=0;j<str.length();j++){
                if(str.charAt(j)<str.charAt(i)) {
                    char temp = str.charAt(i);
                    str.setCharAt(i, str.charAt(j));
                    str.setCharAt(j, temp);
                }
            }
        }
    }
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("listen");
        StringBuilder sb1=new StringBuilder("silent");
        sort(sb);
        sort(sb1);
        System.out.println(sb);
        System.out.println(sb1);
        if(sb.compareTo(sb1) == 0){
            System.out.println("Anagram");
        }else{
            System.out.println("Not an Anagram");
        }


    }
}
