class TrieNode{
    TrieNode[] children=new TrieNode[26];
    boolean isEndOfWord=false;
}
class PrefixTree {

    TrieNode root;
    public PrefixTree() {
         root=new TrieNode();
    }

    public void insert(String word) {
        TrieNode current=root;

        for(int i=0;i<word.length();i++){
            int index=word.charAt(i)-'a';
            if(current.children[index]==null){
                current.children[index]=new TrieNode();
            }
            current=current.children[index]; 
        }
        current.isEndOfWord=true;
    }

    public boolean search(String word) {
            TrieNode node=searchNode(word);
            return node!=null && node.isEndOfWord;
    }

    public boolean startsWith(String prefix) {

            return searchNode(prefix)!=null;
    }
    private TrieNode searchNode(String word){
         TrieNode current=root;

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
