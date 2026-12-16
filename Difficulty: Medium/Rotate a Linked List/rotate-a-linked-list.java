/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
   }
} */

class Solution {
    public Node rotate(Node head, int k) {
        // code here
       Node temp=head;
        if(head.next==null) return head;
        int n=0;
        while(temp!=null){
            n++;
            temp=temp.next;
        }
        int count=1;
        temp=head;
        if(k%n==0) return head;
        while(count<k%n){
            temp=temp.next;
            count++;
           
        }
        Node rotate=temp.next;
        
        temp.next=null;
       Node temp2=rotate;
        while(rotate.next!=null){
            rotate=rotate.next;
        }
        rotate.next=head;
        return temp2;
    }
}