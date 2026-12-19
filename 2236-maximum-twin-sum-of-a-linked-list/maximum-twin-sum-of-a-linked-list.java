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
    public int pairSum(ListNode head) {
       
         ListNode temp=head;
        ListNode slow=head;
         ListNode fast=head;
         ListNode adr=head;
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
             int maxsum=0;
             while(i!=null && j!=null){
                maxsum=Math.max(maxsum,i.val+j.val);
                i=i.next; j=j.next;
             }
             return maxsum;
    }
}