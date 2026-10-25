class Solution {
    public String minWindow(String s, String t) {
        
        int n=s.length();

        if(t.length()>n) return "";
        
        Map<Character,Integer> map=t.chars().
        mapToObj(c->(char)c).collect(Collectors.toMap(ch->ch,ch->1,Integer::sum));

        int i=0;
        int j=0;
        int requiredCount=t.length();
        int minimumWindowSize=Integer.MAX_VALUE;
        int  currenWindowSize=0;
        int start_i=0;

        while(j<n){
            char endChar=s.charAt(j);
            if(map.containsKey(endChar) && map.get(endChar)>0){
                requiredCount--;
            }
            map.put(endChar,map.getOrDefault(endChar,0)-1);

            while(requiredCount==0){
                currenWindowSize=j-i+1;
                if(currenWindowSize<minimumWindowSize){
                    minimumWindowSize=currenWindowSize;
                    start_i=i;
                }
                char startChar=s.charAt(i);
                map.put(startChar,map.getOrDefault(startChar,0)+1);

                if(map.get(startChar)>0){
                        requiredCount++;
                }
                i++;



            }

            j++;
        }
        
        return minimumWindowSize==Integer.MAX_VALUE?"":s.substring(start_i,start_i+minimumWindowSize);

        

    }
}
