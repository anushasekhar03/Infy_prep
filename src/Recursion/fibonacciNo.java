package Recursion;

public class fibonacciNo {
    public static void main(String[] args) {
        int res=fun(5);
        System.out.println(res);
    }
    public static int fun(int n){
        if(n<=1){
            return n;
        }
        return fun(n-1)+fun(n-2);
    }
}
