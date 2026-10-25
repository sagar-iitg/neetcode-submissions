class Solution {
    public int climbStairs(int n) {
        return solve(n);
    }
    
    public int solve(int n){
        if(n==1 || n==0) return 1;
        

        return solve(n-1)+solve(n-2);
    }

}
