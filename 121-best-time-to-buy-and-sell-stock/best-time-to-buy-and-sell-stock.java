class Solution {
    public int maxProfit(int[] prices) {
        int minp = Integer.MAX_VALUE;
        int ans = 0;
        for(int i = 0 ; i < prices.length ; i++){
            int diff = prices[i] - minp;
            if(prices[i]<minp) minp = prices[i];
            if(diff > ans) ans = diff;
        }
        return ans;
    }
}