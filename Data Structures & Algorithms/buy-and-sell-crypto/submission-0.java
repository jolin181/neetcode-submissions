class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int n=prices.length;
        int cur=prices[0];

        for(int i=1;i<n;i++){
           if(prices[i]>cur){
            max=Math.max(max,prices[i]-cur);
           }
           else{
            cur=prices[i];
           }
        }
        return max;
    }
}
