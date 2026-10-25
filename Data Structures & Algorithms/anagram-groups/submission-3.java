class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String,List<String>>  map=new HashMap<>();

        for(String s:strs){
            
            char[] ch=s.toCharArray();
            //Arrays.sort(ch);
            //String key=new String(ch);
            String key=hash(ch);


            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(s);
            
        }
        return map.values().stream().toList();
    }
    public String hash(char[] ch){
        int[] fre=new int[26];
        
        for(int i=0;i<ch.length;i++){
            fre[ch[i]-'a']++;
        }
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<=25;i++){
        if(fre[i]!=0)
            ans.append((char)(i + 'a')).append(fre[i]);
        }
        return ans.toString();

    }
}
