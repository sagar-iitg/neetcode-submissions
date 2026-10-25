class Solution {
    public int coinChange(int[] coins, int amount) {

        int[] dp=new int[amount+1];
        Arrays.fill(dp,-1);
        int res= solve(coins,amount,dp);
        if(res==Integer.MAX_VALUE) return -1;
        return res;
    }

    public int solve(int[] coins,int amount,int[] dp){

        if(amount==0)
        {
            return 0;
        }

        if(amount<0)
        {
            return Integer.MAX_VALUE;
        }
        if(dp[amount]!=-1) return dp[amount];
        int minimumNoOfCoins=Integer.MAX_VALUE;
        for(int i=0;i<coins.length;i++){

            int ans=solve(coins,amount-coins[i],dp);
            if(ans!=Integer.MAX_VALUE){
                minimumNoOfCoins=Math.min(minimumNoOfCoins,ans+1);
            }
        }
        return dp[amount]=minimumNoOfCoins;
    }
}
