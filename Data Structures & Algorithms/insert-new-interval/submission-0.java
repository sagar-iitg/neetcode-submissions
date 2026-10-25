class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        
        int n=intervals.length;
        int[][] arr=new int[n+1][2];
        for(int i=0;i<intervals.length;i++){
            arr[i][0]=intervals[i][0];
             arr[i][1]=intervals[i][1];
        }
        arr[n][0]=newInterval[0];
        arr[n][1]=newInterval[1];
        Arrays.sort(arr,Comparator.comparingInt((int[] x)->x[0]));
        List<List<Integer>> ans=new ArrayList<>();

        int x1=arr[0][0];
        int y1=arr[0][1];
        for(int i=1;i<arr.length;i++){
            int x2=arr[i][0];
            int y2=arr[i][1];

            if(y1>=x2){
                y1=Math.max(y1,y2);
            }else{
                ans.add(List.of(x1,y1));
                x1=x2;
                y1=y2;
            }
        } 
        ans.add(List.of(x1,y1));
        return ans.stream()
              .map(l -> new int[]{l.get(0), l.get(1)})
              .toArray(int[][]::new);

    }
}
