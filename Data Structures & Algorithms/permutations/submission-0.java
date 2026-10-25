class Solution {
    public List<List<Integer>> permute(int[] nums) {
        
      List<List<Integer>> ans=new ArrayList<>();
     permutation(nums,ans,0);
      return ans;  
    }

    private void permutation(int[] nums, List<List<Integer>> ans,int index){


        //base case
        if(index==nums.length){

            ans.add(Arrays.stream(nums).boxed().toList());
            return;
        }

        for(int j=index;j<nums.length;j++){
            swap(nums,index,j);
            permutation(nums,ans,index+1);
            //backtrack
            swap(nums,index,j);


        }
    }
       private static void swap(int[] charArray, int i, int j) {

        int temp=charArray[i];
        charArray[i]=charArray[j];
        charArray[j]=temp;
    }
}
