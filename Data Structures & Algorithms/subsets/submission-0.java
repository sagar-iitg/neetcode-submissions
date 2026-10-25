class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        solve(nums,ans,0,new ArrayList<>());
        return ans;
    }

    void solve(int[] nums,List<List<Integer>> ans,
    int index,ArrayList<Integer> temp){


        if(index==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        //include
        temp.add(nums[index]);
        solve(nums,ans,index+1,temp);
        temp.remove(temp.size()-1);
        //exclude
         solve(nums,ans,index+1,temp);

    }
}
