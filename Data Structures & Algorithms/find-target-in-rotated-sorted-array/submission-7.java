class Solution {
    public int search(int[] nums, int target) {
    
       return binarySearch(nums,target,0,nums.length-1);
    }
    public static int binarySearch(int[] arr,int target,int start,int end){

        //base case
        if(start>end) return -1;  

        int mid=(start+end)>>>1;

       

            if(arr[mid]==target) return mid;
            //left section is sorted
            if(arr[start]<=arr[mid]){
                if(arr[start]<=target && arr[mid]>target){
                    return binarySearch(arr,target,start,mid-1);
                }else{
                    return binarySearch(arr,target,mid+1,end);
                }
            }
            //right section is sorted
            else{
                if(arr[mid]<target && arr[end]>=target){
                    return binarySearch(arr,target,mid+1,end);
                }
                 else{
                    return binarySearch(arr,target,start,mid-1);
                 }
            }
       

       
        
    }
}
