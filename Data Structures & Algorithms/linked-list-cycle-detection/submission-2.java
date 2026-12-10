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
    public boolean hasCycle(ListNode head) {
        // tortoise and hare algorithm (2 pointer technique, floyd's algo)
        ListNode fast = head; // initiate fast pointer
        ListNode slow = head; //initiate slow pointer

        while(fast != null && fast.next != null){
            fast = fast.next.next; // advance by two
            slow = slow.next; // advance by one
            
            if(slow == fast){
                return true; // if they meet, then cycle exists
            }
        }
        return false;
    }
}
