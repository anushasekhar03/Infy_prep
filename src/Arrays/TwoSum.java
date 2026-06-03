package Arrays;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int arr[] = {2, 6, 7, 11, 15};
        int target = 17;
        //TwoSum(arr, target);
        int res[]=TwoSum(arr,target);
        System.out.println(Arrays.toString(res));
    }

    //    public static int[] TwoSum(int arr[],int target){
//        for(int i=0;i<arr.length;i++) {
//            for (int j = 1; j< arr.length; j++) {
//                if (arr[i] + arr[j] == target) {
//                    return new int[]{i, j};
//                }
//            }
//        }
//            return new int[]{-1,-1};
//        }
//    public static void TwoSum(int arr[], int target) {
//        HashMap<Integer, Integer> map = new HashMap<>();
//        int count = 0;
//        for (int i = 0; i < arr.length; i++) {
//            int diff = target - arr[i];
//            if (map.containsKey(diff)) {
//                //return new int[] {map.get(diff),i};
//                count++;
//            } else {
//                map.put(arr[i], 1);
//            }
//        }
//        System.out.println(count);
//
//    }
    public static int[] TwoSum(int arr[], int target) {
        int l = 0;
        int r = arr.length - 1;
        while (l < r) {
            int sum = arr[l] + arr[r];
            if (sum == target) {
                return new int[]{l, r};
            } else if (sum < target) {
                l++;
            } else r--;
        }
        return new int[]{-1, -1};

    }
}