class Solution {
    public void setZeroes(int[][] matrix) {
        
        int row=matrix.length;
        int col=matrix[0].length;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(matrix[i][j]==0)
                {
                    markRow(matrix,i);
                    markCol(matrix,j);

                }
            }
        }
         for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(matrix[i][j]==-1)
                {
                    matrix[i][j]=0;

                }
            }
        }


    }
    private void markRow(int[][] matrix,int i){
        for(int k=0;k<matrix[i].length;k++){
            if(matrix[i][k]!=0){
                matrix[i][k]=-1;
            }
        }
    }
    private void markCol(int[][] matrix,int j){
        for(int k=0;k<matrix.length;k++){
            if(matrix[k][j]!=0){
                matrix[k][j]=-1;
            }
        }
    }
}
