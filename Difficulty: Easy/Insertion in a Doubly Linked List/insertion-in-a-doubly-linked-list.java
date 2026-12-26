/* Structure of Doubly Linked List Node
class Node
{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data = data;
        next = prev = null;
    }
}
*/

class Solution {
    Node insertAtPos(Node head, int p, int x) {
        // code here
        Node nn=new Node(x);
        Node temp=head;
        for(int i=0;i<p;i++){
            temp=temp.next;
        }
        if(temp.next==null){
            temp.next=nn;
            nn.prev=temp;
            return head;
        }
        if(head.next==null && p==0){
            head.next=nn;
            nn.prev=head;
            return head;
        }
        
        nn.next=temp.next;
        temp.next.prev=nn;
        temp.next=nn;
        nn.prev=temp;
        return head;
        
    }
}