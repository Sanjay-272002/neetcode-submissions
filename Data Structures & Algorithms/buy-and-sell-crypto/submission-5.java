class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0];
        int res=0;
        for(int price:prices){
            buy=Math.min(price,buy);
            res=Math.max(res,price-buy);
        }

        return res;
    }
}
