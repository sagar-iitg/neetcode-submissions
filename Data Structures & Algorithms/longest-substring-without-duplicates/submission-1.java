class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        Set<Character> set=new HashSet<>();


        int start=0,end=0;
        int n=s.length();
        int max=Integer.MIN_VALUE;

        while(end<n){

            if(!set.contains(s.charAt(end))){
                set.add(s.charAt(end));
                end++;
            }
            else{
                set.remove(s.charAt(start));
                start++;
            }
            max=Math.max(max,set.size());

        }
        return max==Integer.MIN_VALUE?0:max;
    }
}
