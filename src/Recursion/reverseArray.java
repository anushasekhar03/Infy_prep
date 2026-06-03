package Recursion;
import java.util.*;

public class reverseArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int left=0;
        int right=arr.length-1;
        revarray(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void revarray(int [] arr,int left,int right){
       if(left>=right){
           return ;
       }
       int temp=arr[left];
       arr[left]=arr[right];
       arr[right]=temp;
       revarray(arr,left+1,right-1);
    }
}
