package Recursion;
import java.util.*;

public class subsequences {
        static void subsequence(int[] arr, int index, List<Integer> list) {
            if (index == arr.length) {
                System.out.println(list);
                return;}
            list.add(arr[index]);
            subsequence(arr, index + 1, list);
            list.remove(list.size() - 1);
            subsequence(arr, index + 1, list);}
        public static void main(String[] args) {
            int[] arr = {3,1};
            subsequence(arr, 0, new ArrayList<>());
        }
    }
