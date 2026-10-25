class Solution {
    public int numDecodings(String s) {
         int[] mem = new int[s.length()];
         Arrays.fill(mem, -1);
        return recursiveDecode(s,0,mem);
    }
    private static int recursiveDecode(String s,int index,int[] mem){

        if(index==s.length()) return 1;

        if(mem[index]!=-1) return mem[index];

        if(s.charAt(index)=='0') return 0;

        int ways=recursiveDecode(s,index+1,mem);
        if(index+1<s.length() && Integer.parseInt( s.substring(index,index+2) )<=26){
            ways=ways+recursiveDecode(s,index+2,mem);

        }
        mem[index]=ways;
        return ways;
    }
}