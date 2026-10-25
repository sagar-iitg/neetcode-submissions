class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        Map<Integer,Integer> freqMap=new HashMap<>();

        for(int i=0;i<nums.length;i++){

            if(!freqMap.containsKey(nums[i])){
                freqMap.put(nums[i],1);
            }else{
                freqMap.put(nums[i],freqMap.get(nums[i])+1);
            }
        }

        for(Map.Entry<Integer,Integer> entry:freqMap.entrySet()){
            if(entry.getValue()>1){
                return true;
            }
        }
        return false;
    }
}