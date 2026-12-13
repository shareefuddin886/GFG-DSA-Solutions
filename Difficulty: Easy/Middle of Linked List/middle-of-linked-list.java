/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    int getMiddle(Node head) {
        // code here
        int len=0;
       Node temp=head;
        while(temp!=null){
            temp=temp.next;
            len++;
        }
        int index=len/2;
        
        int i=0;
        Node tem=head;
        while(i<=index){
            if(i==index){
                return tem.data;
            }
            tem=tem.next;
            i++;
        }
        return -1;
    }
}