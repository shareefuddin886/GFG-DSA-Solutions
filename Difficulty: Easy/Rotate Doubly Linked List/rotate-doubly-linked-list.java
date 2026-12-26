/* Structure of a doubly link list node
class Node {
    int data;
    Node prev, next;
    Node(int x) {
        data = x;
        prev = null;
        next = null;
    }
}*/

class Solution {
    public Node rotateDLL(Node head, int k) {
        // code here
        if(head==null) return head;
        if(head.next==null) return head;
        
      Node  tail=head;
     int len=1;
        while(tail.next!=null){
            tail=tail.next;
            len++;
        }
        if(len==k) return head;
        k=k%len;
        Node temp=head;
        for(int i=1;i<k;i++){
            temp=temp.next;
        }
        Node adr=temp.next;
        temp.next.prev=null;
        temp.next=null;
        tail.next=head;
        return adr;
        
        
        
       
    }
}