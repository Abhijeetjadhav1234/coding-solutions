class Solution {
    public int maxProfit(int[] prices) {
        int ans=0;
        int maxx=Integer.MIN_VALUE;
        int minn=Integer.MAX_VALUE;
        for(int num:prices){
         minn=Math.min(minn,num);
         maxx=Math.max(maxx,num-minn);
        }
        if(maxx==Integer.MIN_VALUE){
            return 0;
        }
        return maxx;
    }
}