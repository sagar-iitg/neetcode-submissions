class Solution {
    public void rotate(int[][] matrix) {
        

        //transpose matrix

        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix.length;j++){
                if(i!=j)
                  swap(matrix,i,j);
            }
        }
        System.out.println(Arrays.deepToString(matrix));

        for(int k=0;k<matrix.length;k++){
            reverseRow(matrix[k]);
        }
    }

    public void swap(int[][] matrix,int i,int j){
        int temp=matrix[i][j];
        matrix[i][j]=matrix[j][i];
        matrix[j][i]=temp;
    }
    public void reverseRow(int[] arr){

        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}
