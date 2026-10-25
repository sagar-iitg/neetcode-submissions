class Solution {
    public boolean canJump(int[] nums) {
        
        int n=nums.length;
        int finalPosition=n-1;

        for(int i=n-2;i>=0;i--){

            if(nums[i]+i>=finalPosition){
                finalPosition=i;
            }
        }
    

        return finalPosition==0?true:false;
    }
}
