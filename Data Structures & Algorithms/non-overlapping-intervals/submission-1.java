class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
         Arrays.sort(intervals, Comparator.comparingInt(x -> x[1]));
        int x1=intervals[0][0];
        int y1=intervals[0][1];
        int count=0;
    

        for(int i=1;i<intervals.length;i++){

            int x2=intervals[i][0];
            int y2=intervals[i][1];
            //overlap
            if(y1>x2){
                count++;
            }else{
                x1=x2;
                y1=y2;
            }
           
           
        }
       
        return count;
    }
}
