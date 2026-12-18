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
    public ListNode oddEvenList(ListNode head) {
    ListNode dummy1=new ListNode(-1);
    ListNode dummy2=new ListNode(-2);
    ListNode curr=head;
    ListNode i=dummy1;
    ListNode j=dummy2;
    int index=1;
    while(curr!=null){
        if(index % 2 !=0){
            i.next=curr;
            i=curr;

            
        }
        else{
            j.next=curr;
            j=curr;
        }
        curr=curr.next;
        index++;
    }
    i.next=dummy2.next;
    j.next=null;
    return dummy1.next;

    }
}