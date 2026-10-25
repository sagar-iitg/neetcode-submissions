class Solution {
    public String longestPalindrome(String s) {
        
        String ans="";
        for(int i=0;i<s.length();i++){
            String even=expand(s,i,i+1);
            if(even.length()>ans.length()) ans=even;
            String odd=expand(s,i,i);
            if(odd.length()>ans.length()) ans=odd;
        }
        return ans;
    }

    String expand(String s,int start,int end){

        while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){

            start--;
            end++;
        }
        return s.substring(start+1,end);
    }
}
