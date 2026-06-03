package Recursion;

public class sumOfNos {
    public static void main(String[] args) {
        int res=fun(5);
        System.out.println(res);

    }
    public static int fun(int n){
        if (n == 0) {
            return 0;
        }
        return n+fun(n-1);
    }
}
