package Strings;

public class frequencyOfRepeatedStrings {
    public static void main(String[] args) {

                String str = "mississippi".toLowerCase();
                String checked = "";

                for(int i=0; i<str.length(); i++){
                    int count = 1;
                    if(checked.indexOf(str.charAt(i)) == -1){ // pehle count nahi kiya
                        for(int j=i+1; j<str.length(); j++){
                            if(str.charAt(i) == str.charAt(j)){
                                count++;
                            }
                        }
                        if(count > 1){
                            System.out.println(str.charAt(i) + " repeats " + count + " times");
                        }
                        checked += str.charAt(i);
                    }
                }
            }
        }

