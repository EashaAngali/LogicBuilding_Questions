package Strings;

import java.util.Scanner;

public class ReverseOrderOfWords {

static void sort(StringBuilder str){
            int j = 0, l = str.length() - 1;
                while (j < l) {
                char temp = str.charAt(j);
                str.setCharAt(j, str.charAt(l));
                str.setCharAt(l, temp);
                    j++;
                    l--;
    }
}
public static void reverseByword(StringBuilder str){
    int n=str.length();
    sort(str);
    int count=0;
    for(int i=0;i<n;i++) {
        char ch = str.charAt(i);
        if (ch == ' ') {
            int j = count, l = i - 1;
            while (j < l) {
                char temp = str.charAt(j);
                str.setCharAt(j, str.charAt(l));
                str.setCharAt(l, temp);
                j++;
                l--;
            }
            count=i+1;
        }
    }
    int j = count, l = n - 1;
    while (j < l) {
        char temp = str.charAt(j);
        str.setCharAt(j, str.charAt(l));
        str.setCharAt(l, temp);
        j++;
        l--;
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder str=new StringBuilder(sc.nextLine());
        reverseByword(str);
        System.out.println(str.toString());
    }
}
