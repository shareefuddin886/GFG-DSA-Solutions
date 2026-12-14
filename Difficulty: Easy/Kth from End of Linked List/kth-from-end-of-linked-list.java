/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
        // code here
        Node temp=head;
        
        for(int i=0;i<k;i++){
            if(temp==null) return -1;
            temp=temp.next;
          
        }
    
        Node slow=head;
        Node fast=temp;
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        return slow.data;
    }
}