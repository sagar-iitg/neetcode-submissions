class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        Integer[][] dp=new Integer[text1.length()][text2.length()];
        return solve(text1,text2,0,0,dp);
    }

    private int solve(String text1,String text2,int i,int j,Integer[][] dp){
            if(i==text1.length()) return 0;
            if(j==text2.length()) return 0;

            if(dp[i][j]!=null) return dp[i][j];

            if(text1.charAt(i)==text2.charAt(j)){
                return dp[i][j]= 1+solve(text1,text2,i+1,j+1,dp);
            }else{
                int left=solve(text1,text2,i,j+1,dp);
                int right=solve(text1,text2,i+1,j,dp);
                return dp[i][j]= Math.max(left,right);
            }

    
    }


}
