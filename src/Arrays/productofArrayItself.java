package Arrays;


public class productofArrayItself {
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int res[]=productArray(arr);
        for(int num:res){
            System.out.print(num+ " ");
        }
    }
    public static int[] productArray(int arr[]) {
        int n = arr.length;
        int res[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            int prod = 1;
            for (int j = 0; j < arr.length; j++) {
                if (i != j) {
                    prod = prod * arr[j];
                }
            }
            res[i] = prod;
        }
        return res;
    }
}
