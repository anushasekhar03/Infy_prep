package Recursion;

public class factorial {
    public static void main(String[] args) {
        int res=fun(5);
        System.out.println(res);
    }
    public static int fun(int n){
        if(n==1){
            return 1;
        }
        return n*(fun(n-1));
    }

}
