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
    public ListNode reverse(ListNode head){
        ListNode curr=head;
        ListNode prev=null;
        ListNode fast=null;
        while(curr!=null){
            fast=curr.next;
            curr.next=prev;
            prev=curr;
            curr=fast;
        }
        return prev;
    }
    public ListNode removeNodes(ListNode head) {
        
        ListNode prev=reverse(head);

        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        int data=prev.val;
        while(prev!=null){
            if(prev.val>=data){
                data=prev.val;
                temp.next=prev;
                temp=prev;
                prev=prev.next;
            }
            else{
                prev=prev.next;
            }
        }
        temp.next=null;
         head=reverse(dummy.next);
        
        return head;

    }
}