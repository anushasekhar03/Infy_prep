package Arrays;

import java.util.HashMap;
import java.util.Map;

public class majorityElement {
    public static void main(String[] args) {
        int arr[]={2,2,1,1,1,1,1,2,2};
        //int res=majorityEle(arr);
        int res=majorityElement(arr);
        System.out.println(res);
    }

//    public static int majorityEle(int arr[]) {
//        HashMap<Integer, Integer> map = new HashMap<>();
//        int n = arr.length ;
//        for (int i = 0; i < arr.length; i++) {
//                map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
//            }
//        for (int Key : map.keySet()) {
//            int freq = map.get(Key);
//            if (freq > n / 2) {
//                return Key;
//            }
//        }
//        return -1;
//    }
public static int majorityElement(int[] nums) {
    int cand=0;
    int count=0;
    for(int i=0;i<nums.length;i++){
        if(count==0){
            cand=nums[i];
        }
        if(cand==nums[i]){
            count++;
        }
        else count--;
    }

    return cand;
}
}
