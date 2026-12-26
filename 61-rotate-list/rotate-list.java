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
    public ListNode rotateRight(ListNode head, int k) {

        // code here
        if (head == null)
            return head;
        ListNode temp = head;
        int n = 0;
        while (temp != null) {

            temp = temp.next;
            n++;
        }
        int count = 1;
        ListNode slow = head;
        ListNode fast = head;

        if (k % n == 0)
            return head;
        k = k % n;

        while (count <= k + 1) {
            fast = fast.next;
            count++;

        }
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;

        }
        ListNode a = slow.next;
        ListNode newhead = a;
        slow.next = null;
        while (a.next != null) {
            a = a.next;
        }
        a.next = head;
        return newhead;

    }
}