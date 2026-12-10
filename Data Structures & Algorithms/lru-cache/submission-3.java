class LRUCache {
    class Node {
        public Node prev;
        public Node next;
        public int key;
        public int value;
        public Node(Node prev, int key, int value, Node next) {
            this.prev=prev;
            this.key=key;
            this.value=value;
            this.next=next;
        }
    }

    Node head;
    Node tail;
    HashMap<Integer,Node> hm;
    int cap;

    public LRUCache(int capacity) {
        head=null;
        tail=null;
        hm = new HashMap<>();
        cap=capacity;
    }
    
    public int get(int key) {
        if(hm.containsKey(key)) {
            Node res = hm.get(key);
            appendFront(res);
            // printLRU();
            return res.value;
        } else {
            // printLRU();
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(hm.containsKey(key)) {
            Node res = hm.get(key);
            res.value=value;
            appendFront(res);
        } else {
            Node res = new Node(null,key,value,null);
            if(head==null) {
                head=res;
                tail=res;
            } else {
                head.prev=res;
                res.next=head;
                head=res;
            }
            hm.put(key,head);
            if(hm.size()>cap){
                removeLast();
            }
        }
        // printLRU();
    }

    private void appendFront(Node n) {
        if(n==head) return;
        if(n.prev!=null) n.prev.next=n.next;
        if(n.next!=null) n.next.prev=n.prev;
        if(n==tail&& n.prev!=null) tail=n.prev;
        n.prev=null;
        n.next=head;
        head.prev=n;
        head=n;
    }

    private void removeLast() {
        // if(tail.prev!=null) {
        if(tail!=null) {
            hm.remove(tail.key);
            tail=tail.prev;
            if(tail!=null)tail.next=null;
        }
        // }
    }

    // private void printLRU(){
    //     Node temp = head;
    //     while(temp!=null) {
    //         System.out.printf("[%d,%d] ",temp.key,temp.value);
    //         temp = temp.next;
    //     }
    //     // System.out.println(" "+cc+" "+cap);
    // }
}
