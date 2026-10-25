class Solution {
    public int uniquePaths(int m, int n) {
        return solve(m-1,n-1);
    }
    int solve(int i,int j){

        if(i==0 && j==0) return 1;
        if(i<0 || j<0) return 0;
        return solve(i-1,j)+solve(i,j-1);
    }
}
