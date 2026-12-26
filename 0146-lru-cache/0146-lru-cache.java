class LRUCache {
    class Node{
        int key,value;
        Node prev,next;

        public Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }
    HashMap<Integer,Node> map=new HashMap<>();
    Node head;
    Node tail;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new Node(-1,-1);
        tail=new Node(-1,-1);

        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        Node node=map.get(key);
        if(head.next!=node){
            deleteNode(node);
            InsertAtHead(node);
        }
        return node.value;
    }
    public void deleteNode(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;

    }
    public void InsertAtHead(Node node){
        node.next=head.next;
        node.prev=head;

        head.next.prev=node;
        head.next=node;

    }
    public void put(int key, int value) {
        if(capacity==0) return;
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.value=value;
          if(head.next!=node){
            deleteNode(node);
            InsertAtHead(node);
        }
        }
        else{
            if(map.size()>=capacity){
                Node node=tail.prev;
                map.remove(node.key);
                deleteNode(node);
            }
            Node node=new Node(key,value);
            map.put(key,node);
            InsertAtHead(node);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */