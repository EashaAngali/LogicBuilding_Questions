package Strings;

public class FindFrequencyofAlphbetInString {
    public static void main(String[] args) {
        String str = "Programming".toLowerCase();
//bethar tariqa suggest by chatgpt
        int[] freq = new int[26]; // 26 letters ke liye
        // har char ka count
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){ // sirf alphabets count
                freq[ch - 'a']++;
            }
        }
        // print only duplicates
        for(int i=0; i<26; i++){
            if(freq[i] >= 1){
                System.out.println((char)(i+'a') + " repeats " + freq[i] + " times");
            }
        }
    }
}

