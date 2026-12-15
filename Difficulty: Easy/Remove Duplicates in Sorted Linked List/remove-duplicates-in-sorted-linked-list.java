/* Structure of linked list Node
class Node {
    int data;
    Node next;

    Node(int d) {
      data = d;
      next = null;
    }
}
*/
class Solution {
    Node removeDuplicates(Node head) {
        // code here
        Node temp=head;
        while(temp!=null && temp.next!=null){
            if(temp.data==temp.next.data){
                Node location=temp.next;
                temp.next=temp.next.next;
                location=null;
                
            }
             else temp=temp.next;
        }
        return head;
    }
}