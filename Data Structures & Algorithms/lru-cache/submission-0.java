class LRUCache {


    private static class Node{
        int key,value;
        Node prev,next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }
    Node head=new Node(0,0);
    Node tail=new Node(0,0);
    int capacity;
    Map<Integer,Node> map;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        map=new HashMap<>();
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        
        Node node=map.get(key);
        if(node!=null){
           removeNode(node);
           addNodeBeforeTail(node);
           return node.value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(capacity==0) return;
        Node node=map.get(key);
        if(node!=null){
            node.value=value;
            removeNode(node);
            addNodeBeforeTail(node);
            return;
        }
        if(capacity==map.size())
        {
            Node oldNode=head.next;
            removeNode(oldNode);
            map.remove(oldNode.key);

        }
        Node newNode=new Node(key,value);
        addNodeBeforeTail(newNode);
        map.put(key, newNode);

    }
    
     void removeNode(Node node){

        Node next=node.next;
        Node prev=node.prev;
        prev.next=next;
        next.prev=prev;
    }
    void addNodeBeforeTail(Node node)
    {
        Node curr=tail.prev;
        node.prev=curr;
        curr.next=node;
        node.next=tail;
        tail.prev=node;

    }

}
