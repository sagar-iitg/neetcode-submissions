class Solution {
    public String minRemoveToMakeValid(String s) {
        
        Deque<Integer> st=new ArrayDeque<>();
        List<Integer> removeIndex=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(i);
            }else if(ch==')'){
                if(!st.isEmpty()){
                    st.pop();
                }else{
                    removeIndex.add(i);
                }
            }
        }

        // remove unmatched '('
        while (!st.isEmpty()) {
            removeIndex.add(st.pop());
        }

        System.out.println(removeIndex);
        StringBuilder res=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(!removeIndex.contains(i)){
                res.append(s.charAt(i));
            }
        }
        return res.toString();
    }
}