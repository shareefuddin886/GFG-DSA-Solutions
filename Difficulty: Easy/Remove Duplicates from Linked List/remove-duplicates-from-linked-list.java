/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}*/
class Solution {
    public Node removeDuplicates(Node head) {
        // code here
        HashSet<Integer> set=new HashSet<>();
        Node dummy=new Node(-1);
        Node curr=head;
        Node prev=dummy;
        while(curr!=null){
            if(!set.contains(curr.data)){
                set.add(curr.data);
                prev.next=curr;
                prev=curr;
                curr=curr.next;
            }
            else{
                curr=curr.next;
            }
        }
        prev.next=curr;
        return head;
    }
}