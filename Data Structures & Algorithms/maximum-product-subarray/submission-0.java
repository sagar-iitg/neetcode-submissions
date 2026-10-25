class Solution {
    public int maxProduct(int[] nums) {
        int ans=Integer.MIN_VALUE;
        int maxSofar=1;

        for(int i=0;i<nums.length;i++){
            maxSofar*=nums[i];
            ans=Math.max(ans,maxSofar);
            if(maxSofar==0) maxSofar=1;
        }

         maxSofar=1;
        for(int j=nums.length-1;j>=0;j--){
            maxSofar*=nums[j];
            ans=Math.max(ans,maxSofar);
            if(maxSofar==0) maxSofar=1;
        }
        return ans;

        
    }
}
