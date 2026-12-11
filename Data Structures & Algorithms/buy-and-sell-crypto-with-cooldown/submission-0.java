class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;

        Integer[][]dp=new Integer[n][2];
        return find(prices,0,1,dp,n);
    }
    private int find(int[]prices,int ind,int buy,Integer[][]dp,int n){
        if(ind>=n){
            return 0;
        }
        if(dp[ind][buy]!=null){
            return dp[ind][buy];
        }
        int cur=0;
        if(buy==1){
          cur=Math.max(find(prices,ind+1,0,dp,n)-prices[ind],find(prices,ind+1,1,dp,n));
        }
        else{
            cur=Math.max(find(prices,ind+2,1,dp,n)+prices[ind],find(prices,ind+1,0,dp,n));
        }
        return dp[ind][buy]=cur;
    }
}
