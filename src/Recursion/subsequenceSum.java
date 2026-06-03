package Recursion;

import java.util.ArrayList;
import java.util.List;

public class subsequenceSum {
    public static void main(String[] args) {
        int arr[] = {1, 2, 1};
        List<Integer> list = new ArrayList<>();
        int c = Sum(arr, 0, list, 2, 0);
        System.out.println(c);
    }

    public static int Sum(int arr[], int idx, List<Integer> list, int k, int sum) {
        if (idx == arr.length){
            if (sum == k) {
                return 1;
            }
            return 0;
        }
        //pick
        list.add(arr[idx]);
        sum = sum + arr[idx];
        int left=Sum(arr, idx + 1, list, k, sum);
        //backtrack
        list.remove(list.size() - 1);
        sum = sum - arr[idx];
        //not pick
       int right= Sum(arr, idx + 1, list, k, sum);
        return left+right;
    }
}
