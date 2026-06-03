package Arrays;

public class moveZeroes {
    public static void main(String[] args) {
        int arr[]={0,2,1,2,5,6,0,3,0,0,2};
        moveZeroes(arr);
    }

//    public static void moveZeroes(int arr[]){
//        int i=0;
//        // move non-zero elements forward
//        for(int j=0;j<arr.length;j++){
//            if(arr[j]!=0){
//                arr[i]=arr[j];
//                i++;
//            }
//        }
//        // fill remaining positions with 0
//        for(int k=i;k<arr.length;k++){
//            arr[k]=0;
//        }
//
//        // print array
//        for(int h=0;h<arr.length;h++){
//            System.out.print(arr[h] + " ");
//        }
    public static void moveZeroes(int []arr){
        int i=0;
        for(int j=0;j<arr.length;j++) {
            if (arr[j] != 0) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                i++;
            }
        }
            for(int h=0;h<arr.length;h++){
         System.out.print(arr[h] + " ");
       }

        }
}