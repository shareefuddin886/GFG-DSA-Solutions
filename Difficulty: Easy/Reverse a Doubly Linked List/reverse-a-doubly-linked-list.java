/* Structure of Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
*/
class Solution {
    public Node reverse(Node head) {
        // code here
    Node curr=head;
   Node fast=null;
   Node prev=null;
    while(curr!=null){
        fast=curr.next;
        curr.next=prev;
        curr.prev=fast;
        prev=curr;
        curr=fast;
    }
    return prev;
    }
}