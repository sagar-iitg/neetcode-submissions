class Solution {
    public int lengthOfLIS(int[] nums) {
        return solve(nums,0,-1);
    }

    int solve(int[] nums,int curr,int prev){


        if(curr>=nums.length) return 0;
       
       //include

        int include=0;
        if(prev==-1 || nums[curr]>nums[prev]){
           include=1+solve(nums,curr+1,curr);
        }
      
        //exclude
        int exclude=solve(nums,curr+1,prev);
        return Math.max(exclude,include);
    }
}
