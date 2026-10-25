class Solution {
    public int rob(int[] nums) {
         
        if(nums.length==1) return nums[0];
        int n=nums.length;
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        int ans1=solve(nums,0,dp,n-1);
        Arrays.fill(dp,-1);
        int ans2=solve(nums,1,dp,n);

        return Math.max(ans1,ans2);
    }
    private static int solve(int[] nums,int index,int[] dp,int n){
        if(index>=n) return 0;
        
        if(dp[index]!=-1) return dp[index];
        int left=solve(nums,index+2,dp,n)+nums[index];
        int right=solve(nums,index+1,dp,n);
        return dp[index]=Math.max(left,right);

    }
}
