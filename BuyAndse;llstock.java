class Solution {
    public int maxProfit(int[] prices) {
        int buyingPrice = Integer.MAX_VALUE;
        int MaxProfit=0;
        for (int i=0;i<prices.length;i++){
            if(buyingPrice<prices[i]){
                int profit=prices[i]-buyingPrice;
                MaxProfit=Math.max(MaxProfit,profit);
            }
            else{
                buyingPrice=prices[i];
            }
        }
        return MaxProfit;
        
    }
}
