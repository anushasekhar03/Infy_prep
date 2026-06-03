package Strings;

public class palindrome {
    public static void main(String[] args) {
        String str = "MADAMJI";
        boolean res= palindrome(str);
        System.out.println(res);
    }
    public static boolean palindrome(String str){
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)) {
                return false;
            }
                i++;
                j--;
            }
        return true;
        }

    }