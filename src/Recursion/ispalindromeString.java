package Recursion;

public class ispalindromeString {
    public static void main(String[] args) {
        String s="madaum";
        int left=0;
        int right=s.length()-1;

        boolean res=isPalindrome(s,left,right);
        System.out.println(res);
    }
    static boolean isPalindrome(String s,int left,int right){
        if(left>=right){
            return true;
        }
       if(s.charAt(left)!=s.charAt(right)){
           return false;
       }

        return isPalindrome(s,left+1,right-1);


    }
}
