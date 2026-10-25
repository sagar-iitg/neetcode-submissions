class Solution {
    public boolean isValid(String s) {
        
         Deque<Character> st=new ArrayDeque<>();

        for(char ch:s.toCharArray()){

            if(ch=='(' || ch=='{' || ch=='[')
                 st.push(ch);
            else{
                if(st.isEmpty() ){
                     if(ch=='}'|| ch==']' || ch==')') return false;
                }
                else if(ch=='}'){
                    char top=st.peek();
                    if(top!='{') return false;
                    else st.pop();
                }else if(ch==']'){
                    char top=st.peek();
                    if(top!='[') return false;
                    else st.pop();
                }else if(ch==')'){
                    char top=st.peek();
                    if(top!='(') return false;
                    else st.pop();
                }
            }
        }
        return st.isEmpty();
    }
}
