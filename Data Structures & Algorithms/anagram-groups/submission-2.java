class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String,ArrayList<String>> map=new HashMap<>();

        for(String str:strs){

            char[] key=str.toCharArray();
            Arrays.sort(key);
            String k=new String(key);
            if(map.containsKey(k)==false){
                map.put(k,new ArrayList<>());
            }
            map.get(k).add(str);
        }
     return map.values()
          .stream()
          .collect(Collectors.toList());


    }
}
