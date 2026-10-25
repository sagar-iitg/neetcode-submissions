class Solution {
    public int reverseBits(int n) {
        

        int ans=0;
        for(int i=0;i<=31;i++){

            int bit=n&1;
            int shift=bit<<(31-i);
            ans=ans+shift;
            n=n>>>1;

        }

        return ans;
    }
}
