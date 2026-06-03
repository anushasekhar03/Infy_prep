package Arrays;

public class besttimeToSellStock {
    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};
//        int arr[]={7,1,5,3,6,4};
//        int maxProfit=0;
//        for(int i=0;i<arr.length;i++){
//            for(int j=1;j<arr.length;j++){
//                int profit=arr[j]-arr[i];
//                if(profit>maxProfit){
//                    maxProfit=profit;
//                }
//            }
//        }
//        System.out.println(maxProfit);
//    }
        int res=buyStock(arr);
        System.out.println(res);
    }
    public static int buyStock(int arr[]){
        int minPrice=arr[0];
        int maxProfit=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<minPrice){
                minPrice=arr[i];
            }
            int profit=arr[i]-minPrice;
            if(profit>maxProfit){
                maxProfit=profit;
            }

        }
        return maxProfit;
    }
}