
class PrefixTree {
    PrefixTree[] children;
    boolean isEndOfWord;
    public PrefixTree() {
         children=new PrefixTree[26];
         isEndOfWord=false;
    }

    public void insert(String word) {
        PrefixTree current=this;

        for(int i=0;i<word.length();i++){
            int index=word.charAt(i)-'a';
            if(current.children[index]==null){
                current.children[index]=new PrefixTree();
            }
            current=current.children[index]; 
        }
        current.isEndOfWord=true;
    }

    public boolean search(String word) {
            PrefixTree node=searchNode(word);
            return node!=null && node.isEndOfWord;
    }

    public boolean startsWith(String prefix) {

            return searchNode(prefix)!=null;
    }
    private PrefixTree searchNode(String word){
         PrefixTree current=this;

        for(int i=0;i<word.length();i++){
            int index=word.charAt(i)-'a';
            if(current.children[index]==null){
                return null;
            }
            current=current.children[index]; 
        }
        return current;
    }
}
