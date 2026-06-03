package Arrays;

import java.util.HashSet;

public class containsDupliacate {
    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 4, 5, 6};
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                System.out.println(true);
            } else {
                set.add(arr[i]);
            }

        }
        System.out.println(false);
    }
}
