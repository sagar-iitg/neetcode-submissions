class Solution {
    public int hammingWeight(int n) {
        int c=0;
        int temp=n;
        while(temp>0){
            if((temp&1)==1)
                c++;
            temp=temp/2;
        }
        return c;
    }
}
