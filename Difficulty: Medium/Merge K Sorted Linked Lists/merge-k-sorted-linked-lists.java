/* Linked List Node Structure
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
  public Node merge(Node h1, Node h2) {
 
    Node dummy=new Node(-1);
    Node temp1=h1;
    Node temp2=h2;
    Node temp=dummy;
    while(temp1!=null && temp2!=null){
        if(temp1.data<=temp2.data){
            temp.next=temp1;
            temp=temp1;
            temp1=temp1.next;
        }
        else{
             temp.next=temp2;
            temp=temp2;
            temp2=temp2.next;
        }
    }
    if(temp1==null){
        temp.next=temp2;
    }
    else{
        temp.next=temp1;
    }
    return dummy.next;
  }
  
  
  
  
  public Node mergeKLists(Node[] arr) {
    // code here
    ArrayList<Node> list = new ArrayList<>();
    for (Node ele : arr) {
      list.add(ele);
    }
    while (list.size() > 1) {

      Node h1 = list.get(list.size() - 1);
      Node h2 = list.get(list.size() - 2);
      list.remove(list.size() - 1);
      list.remove(list.size() - 1);
     Node c = merge(h1, h2);
      list.add(c);
    }
    return list.get(0);
  }
}