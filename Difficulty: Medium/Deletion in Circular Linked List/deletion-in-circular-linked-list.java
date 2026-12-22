class Solution {
    Node deleteNode(Node head, int key) {
        if (head == null) return null;

        // Case 1: Only 1 node in the list
        if (head.next == head) {
            return (head.data == key) ? null : head;
        }

        // Case 2: Deleting the head node
        if (head.data == key) {
            Node tail = head;
            while (tail.next != head) { // Find the last node by reference
                tail = tail.next;
            }
            tail.next = head.next; // Point tail to the new head
            return head.next;      // Return the new head
        }

        // Case 3: Deleting a middle or last node
        Node prev = head;
        Node curr = head.next;

        while (curr != head) {
            if (curr.data == key) {
                prev.next = curr.next;
                break;
            }
            prev = curr;
            curr = curr.next;
        }

        return head;
    }
}
