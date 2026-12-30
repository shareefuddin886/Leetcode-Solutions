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
    public ListNode removeNodes(ListNode head) {
        Stack<Integer> stk=new Stack<>();
        ListNode temp=head;
        while(temp!=null){
            if(stk.isEmpty()){
                stk.push(temp.val);
                temp=temp.next;
            }
            else if(temp.val<=stk.peek()){
                stk.push(temp.val);
                temp=temp.next;
            }
            else{
                stk.pop();
            }
        }
        ListNode dummy=new ListNode(-1);
         temp=dummy;
        while(!stk.isEmpty()){
             int ele=stk.pop();
            ListNode nn=new ListNode(ele);
            temp.next=nn;
            temp=nn;

           
        }
        ListNode curr=dummy.next;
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
}