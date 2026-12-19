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
    public void reorderList(ListNode head) {
        if(head.next==null) return;
         ListNode temp=head;
        ListNode slow=head;
         ListNode fast=head;
         while( fast!= null&& fast.next != null){
    temp=slow;
    slow=slow.next;
    fast=fast.next.next;
   }

    ListNode curr=slow; 
    temp.next=null;
             ListNode forw=null;
             ListNode pre=null;
             while(curr!=null){
                 forw=curr.next;
                 curr.next=pre;
                 pre=curr;
                 curr=forw;

             }
             ListNode i=head;
             ListNode j=pre;
             ListNode dummy=new ListNode(-1);
             temp=dummy;
             while(i!=null && j!=null){
                temp.next=i;
                temp=i;
                i=i.next;
                temp.next=j;
                temp=j;
                j=j.next;

             }
              

    }
}