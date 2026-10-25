class Solution {
    public int characterReplacement(String s, int k) {
        
        int n=s.length();
        int i=0;
        int j=0;
        int[] freq=new int[26];
        int maxfreqInWindow=0;
        int ans=0;
        while(j<n){
            freq[s.charAt(j)-'A']++;
            maxfreqInWindow=Math.max(maxfreqInWindow, freq[s.charAt(j)-'A']);
            int currentWindowLength=j-i+1;
            if(currentWindowLength-maxfreqInWindow>k){
                freq[s.charAt(i)-'A']--;
                i++;
            }
            currentWindowLength=j-i+1;
            ans=Math.max(ans,currentWindowLength);
            j++;
        }
        return ans;
    }
}
