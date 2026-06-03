package Recursion;

public class printNTimes {
    public static void main(String[] args) {
        fun(1);
    }
    public static void fun(int n){
        if(n>5){
            return;
        }
        System.out.println(n);
        fun(n+1);
    }
}
