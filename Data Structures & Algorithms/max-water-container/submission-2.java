class Solution {
    public int maxArea(int[] heights) {
        
       int i=0;
       int j=heights.length-1;
       int ans=Integer.MIN_VALUE;
       while(i<j)
       {

            int width=j-i;
            int height=Math.min(heights[i],heights[j]);
             ans=Math.max(ans,width*height);
            if(heights[i]>heights[j]){
                j--;
            }else{
                i++;
            }
       }
       return ans;
       
    }
}
