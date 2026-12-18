/* Structure of linked list Node
class Node {
  public:
    int data;
    Node* next;

    Node(int x) {
        data = x;
        next = null;
    }
};
*/
class Solution {
  public Node partition(Node head, int x) {
    // code here
    Node dummy1 = new Node(-1);
    Node dummy2 = new Node(-1);
    Node dummy3 = new Node(-1);
    Node i = dummy1;
    Node j = dummy2;
    Node k = dummy3;
    Node curr = head;
    while (curr != null) {
      if (curr.data < x) {
        i.next = curr;
        i = curr;
      
      }
      else if (curr.data == x) {

        j.next = curr;
        j = curr;
        
      }

      else {

        k.next = curr;
        k = curr;
        
      }
      curr=curr.next;
    }
     k.next=null;
    j.next=dummy3.next;
    i.next=dummy2.next;
   
    return dummy1.next;
  }
}
