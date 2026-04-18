package Strings;

public class palindrom {
    public static void main(String[] args) {
        String str= "madam";
        int i=0,j=str.length()-1;

        boolean found=false;
        while(i<j){
            if(str.charAt(i)==str.charAt(j)){
               found=true;
            }
            i++;
            j--;
        }
        if(found==true){
            System.out.println("Palindrom");
        }else System.out.println("not a palindrom");
    }
}
