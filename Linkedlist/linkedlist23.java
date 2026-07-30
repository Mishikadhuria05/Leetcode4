import java.util.PriorityQueue;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public linkedlist23 mergeKLists(linkedlist23[] lists) {

        PriorityQueue<linkedlist23> pq = new PriorityQueue<>((a, b) -> a.val - b.val);

        // Add the first node of each list
        for (linkedlist23 node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }


        

        linkedlist23 dummy = new linkedlist23(-1);
        linkedlist23 current = dummy;

        while (!pq.isEmpty()) {
            linkedlist23 smallest = pq.poll();

            current.next = smallest;
            current = current.next;

            if (smallest.next != null) {
                pq.offer(smallest.next);
            }
        }

        return dummy.next;
    }
}