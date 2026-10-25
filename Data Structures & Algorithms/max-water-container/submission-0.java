class Solution {
    public int maxArea(int[] heights) {
        
        int ans=Integer.MIN_VALUE;
        int i=0;
        int j=heights.length-1;
        while(i<j){
            int width=j-i;
            int height=Math.min(heights[i],heights[j]);
            ans=Math.max(ans,height*width);
            if(heights[i]<heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return ans;
    }
}
