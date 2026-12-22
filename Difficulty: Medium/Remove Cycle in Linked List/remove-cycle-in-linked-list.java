/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
} */
class Solution {
    public static void removeLoop(Node head) {
        if (head == null) return;
        // code here
        Node slow=head;
        Node fast=head;
       boolean result=false;
       Node prev=null;
        while(fast!=null &&  fast.next!=null ){
            prev=slow;
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                result=true;
                break;
            }
            
        }
        
        if(result==false){
            return ;
        }
       
        Node temp=head;
        while(slow!=null){
           
            if(slow==temp){
                prev.next=null;
                break;
            }
            prev=slow;
            slow=slow.next;
            temp=temp.next;
        }
        return;
    }
}