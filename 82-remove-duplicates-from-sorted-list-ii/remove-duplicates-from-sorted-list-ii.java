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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null || head.next==null) return head;
        HashSet<Integer> set = new HashSet<>();
        ListNode i = head;
        ListNode j = head.next;
        while (j != null) {
            if (i.val == j.val) {
                set.add(i.val);
                i = i.next;
                j = j.next;
            } else {
                i = i.next;
                j = j.next;
            }
        }
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        ListNode curr = head;
        while (curr != null) {
            if (!set.contains(curr.val)) {

                temp .next= curr;
                temp=curr;
                curr = curr.next;
            }
            else curr = curr.next;
        }
        temp.next=null;
        return dummy.next;
    }

}
