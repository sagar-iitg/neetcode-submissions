class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        Integer[][] dp=new Integer[n+1][n+1];
        return solve(nums,0,-1,dp);
    }

    int solve(int[] nums,int curr,int prev, Integer[][] dp){

        

        if(curr>=nums.length) return 0;

        if(dp[curr][prev+1]!=null) return dp[curr][prev+1];
       //include

        int include=0;
        if(prev==-1 || nums[curr]>nums[prev]){
           include=1+solve(nums,curr+1,curr,dp);
        }
      
        //exclude
        int exclude=solve(nums,curr+1,prev,dp);
        return dp[curr][prev+1]=Math.max(exclude,include);
    }
}
