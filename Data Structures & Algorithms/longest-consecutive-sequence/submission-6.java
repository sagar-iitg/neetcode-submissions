class Solution {
    public int longestConsecutive(int[] nums) {
        

        if(nums.length==0) return 0;
        Set<Integer> set=new HashSet<>();

        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int ans=Integer.MIN_VALUE;

        for(Integer ele:set){
            
            if(!set.contains(ele-1)){
                    int count=1;
                    while(set.contains(ele+1)){
                        ele++;
                        count++;
                    }
                    ans=Math.max(ans,count);
            }
        }
        return ans;
    }
}
