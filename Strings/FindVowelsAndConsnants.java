package Strings;

public class FindVowelsAndConsnants {
    public static void main(String[] args) {
          String str="Programming";
        String gtr=str.toLowerCase();
        int vowels=0;
        int consonants=0;
          for(int i=0;i<gtr.length();i++){
              char ch=gtr.charAt(i);
              if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ){
                  vowels++;
              }else{
                  consonants++;
              }
          }
        System.out.println("there are "+consonants+" consonants");
        System.out.println("there are "+vowels+" vowels");
    }
}
