class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int total_no_of_subarray=0;
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int curr_sum=0;
            for(int j=i;j<n;j++){
                curr_sum=curr_sum+nums[j];
                if(curr_sum==k) total_no_of_subarray++;
            }
        }
        return total_no_of_subarray;
    }
}