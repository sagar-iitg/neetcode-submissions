class Solution {
    public int longestConsecutive(int[] nums) {
        
        Arrays.sort(nums);
        int ans=0;
        int lastSmaller=Integer.MIN_VALUE;;
        int c=1;
        for(int i=0;i<nums.length;i++){

            if(nums[i]-1==lastSmaller){
                c=c+1;
              

            }else if(nums[i]!=lastSmaller){
                c=1;

            }
             lastSmaller=nums[i];
            ans=Math.max(ans,c);
        }
        return ans;
    }
}