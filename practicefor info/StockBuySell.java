public class StockBuySell {


 static int getProfit(int[] arr){

        int minValue = arr[0];
        int maxProfit=0;
        for(int i =1;i<arr.length;i++){
            if(arr[i]<minValue){
                minValue = arr[i];
            }
            int profit = arr[i] - minValue;
            if(maxProfit<profit){
                maxProfit = profit;
            }
            System.out.println("BUy price"+"  "+ minValue +" "+ "sell price"+"  "+ arr[i] +" "+ "profit" + maxProfit);


        }
        return maxProfit;

    }


    public static int getProfitBuy(int[] arr){

        int maxProfit=0;
        for(int i =0;i<arr.length;i++){
            for(int k= i+1;k<arr.length;k++){
            int profit = arr[k] - arr[i];
            if(profit>maxProfit){
                maxProfit = profit;

            }
            
            System.out.println("BUy price"+"  "+ arr[k] +" "+ "sell price"+"  "+ arr[i] +" "+ "profit" + maxProfit);


        }
        

    }
    return maxProfit;
}
    public static void main(String[] args) {
        int[] arr ={5,3,1,7,2,9};

        int result =getProfit(arr);
        System.out.println(result);

        int re = getProfitBuy(arr);
        System.out.println(re);



        
    }
    
}
