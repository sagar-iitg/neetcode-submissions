class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        
        int m=matrix.length;
        int n=matrix[0].length;
        int count=0;
        int totalNumber=m*n;

        int startCol=0;
        int startRow=0;
        int endRow=m-1;
        int endCol=n-1;
        List<Integer> ans=new ArrayList<>();

        while(count<totalNumber){

            for(int i=startCol;i<=endCol && count<totalNumber;i++){
                ans.add(matrix[startRow][i]);
                count++;
            }
            startRow++;
            for(int i=startRow;i<=endRow && count<totalNumber;i++){
                 ans.add(matrix[i][endCol]);
                   count++;
            }
            endCol--;
            for(int i=endCol;i>=startCol && count<totalNumber;i--){
                ans.add(matrix[endRow][i]);
                  count++;
            }
            endRow--;
            for(int i=endRow;i>=startRow && count<totalNumber;i--){
                ans.add(matrix[i][startCol]);
                  count++;
            }
            startCol++;
        }
        return ans;
    }
}
