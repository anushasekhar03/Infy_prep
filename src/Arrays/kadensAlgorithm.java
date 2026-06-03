package Arrays;

public class kadensAlgorithm {
    public static void main(String[] args) {
        int arr[] = {5, -1, -6, 2, -4, 8};
        int res = maxSubArray(arr);
        System.out.println(res);
    }

    public static int maxSubArray(int arr[]) {
        int sum = 0;
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (sum > max) {
                max = sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return max;
    }
}