/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
  Node deleteNode(Node head, int key) {
    // code here
    if (head == null) return head;
     
    if (head.next == null && head.data == key) {
      return null;
    }
    Node temp = head;
    Node prev = null;
    while (temp.next != head) {
      prev = temp;
      temp = temp.next;
    }
    temp.next = null;
    if (head.data == key) {
      head = head.next;
      temp.next = head;
      return head;
    }
    if (temp.data == key) {
      prev.next = head;
      return head;
    }
    
    Node curr = head.next;
    prev = head;
    while (curr != null) {

      if (curr.data == key) {
        prev.next = prev.next.next;
        temp.next=head;
        return head;
      } 
      else {
        prev = curr;
        curr = curr.next;
        
      }
    }
    temp.next=head;
    return head;
  }
}