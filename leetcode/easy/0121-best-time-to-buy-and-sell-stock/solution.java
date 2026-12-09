class Solution {
    public int maxProfit(int[] prices) {
        int mini=prices[0];
        int maxprofit=0;
        for(int i=1;i<prices.length;i++){
           int curp=prices[i]-mini;
           maxprofit=Math.max(maxprofit,curp);
           if(prices[i]<mini){
            mini=prices[i];
           }

        }
        return maxprofit;
    }
}