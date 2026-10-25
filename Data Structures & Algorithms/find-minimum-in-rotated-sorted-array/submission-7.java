class Solution {
    public int findMin(int[] arr) {
        
        int ans=Integer.MAX_VALUE;
        int start=0;
        int end=arr.length-1;

        while(start<=end){
            
            int mid=(start+end)>>1;

            if(arr[start]<=arr[mid]){
                ans=Math.min(ans,arr[start]);
                start=mid+1;
            }else {
                ans=Math.min(ans,arr[mid]);
                end=mid-1;
            }
        }
        return ans;


    }
}
