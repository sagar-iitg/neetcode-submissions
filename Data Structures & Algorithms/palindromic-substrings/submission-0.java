class Solution {
    public int countSubstrings(String s) {

        int ans=0;
        for(int i=0;i<s.length();i++){
            ans=ans+expand(s,i,i);
            ans=ans+expand(s,i,i+1);

        }
        return ans;
        
    }

    int expand(String s,int start,int end){
        int count=0;
        while(start>=0 && end<s.length() && s.charAt(start) == s.charAt(end)){
            start--;
            end++;
            count++;
        }
        return count;

    }
}
