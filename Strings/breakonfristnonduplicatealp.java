package Strings;

public class breakonfristnonduplicatealp {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("aabbccde");
        StringBuilder sb1 = new StringBuilder();
        int count=1;
        for(int i=1;i<sb.length();i++){
            if(sb.charAt(i)==sb.charAt(i-1)){
                count++;
            }else{
                sb1.append(sb.charAt(i-1));
                sb1.append(count);
                count = 1;

            }
        }


        sb1.append(sb.charAt(sb.length()-1));
        sb1.append(count);

        for(int i=0;i<sb1.length();i++){
            if(sb1.charAt(i)=='1'){
                System.out.println("The First Non Repeating Alphabet is "+sb1.charAt(i-1));
                break;
            }
        }

    }
}
