class Solution {
    public int[][] merge(int[][] intervals) {
     
        Arrays.sort(intervals, Comparator.comparingInt(x -> x[0]));
        int x=intervals[0][0];
        int y=intervals[0][1];
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=1;i<intervals.length;i++){

            int x1=intervals[i][0];
            int y1=intervals[i][1];
            //overlap
            if(y>=x1){
              y=Math.max(y,y1);
            }else{
                ans.add(List.of(x,y));
                x=x1;
                y=y1;
            }
           
        }
        ans.add(List.of(x,y));
        return ans.stream()
              .map(l -> new int[]{l.get(0), l.get(1)})
              .toArray(int[][]::new);


    }
}
