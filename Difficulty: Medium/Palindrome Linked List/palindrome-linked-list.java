/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public boolean isPalindrome(Node head) {
        // code here
        Node temp=head;
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        
        temp=head;
        for(int i=1;i<count/2;i++){
           temp=temp.next; 
        }

      Node temp2=temp.next;
      temp.next=null;
      Node curr=temp2;
             Node forw=null;
             Node pre=null;
             while(curr!=null){
                 forw=curr.next;
                 curr.next=pre;
                 pre=curr;
                 curr=forw;

             }
             temp=head;
             temp2=pre;
            while(temp!=null && temp2!=null){
                if(temp.data!=temp2.data) return false;
                else{
                    temp=temp.next;
                    temp2=temp2.next;
                }
            }
            return true;
         }
    }
