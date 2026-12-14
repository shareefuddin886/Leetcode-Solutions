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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast=head;
        ListNode slow=head;
       for(int i=0;i<n;i++){
        fast=fast.next;
       }
       ListNode temp=head;
       while(fast!=null){
        temp=slow;
        slow=slow.next;
        fast=fast.next;
        
       } if(head.next==null){
        head=null;
        return head;
       }
       if(slow.next==null){
        temp.next=null;
        return head;
       }
      
       slow.val=slow.next.val;
       slow.next=slow.next.next;
       return head;
    }
}