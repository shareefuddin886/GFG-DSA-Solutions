/* Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public Node deleteMid(Node head) {
        // code here
        if(head==null) return head;
        if(head.next==null){
            head=null;
            return head;
        }
        Node slow=head; Node fast=head;
        
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
           
        }
        if(head.next.next==null){
            head.next=null;
            return head;
        }
        slow.data=slow.next.data;
        slow.next=slow.next.next;
        return head;
    }
}