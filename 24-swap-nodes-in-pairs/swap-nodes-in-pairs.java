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
    public ListNode swapPairs(ListNode head) {
        if( head==null || head.next==null ) return head;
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
    i.next=null;
    j.next=null;
    ListNode temp1=dummy1.next;
    ListNode temp2=dummy2.next;
    ListNode temp=dummy2;
    int count=1;
    while(temp1!=null && temp2!=null){
       if(count%2!=0){
        temp.next=temp2;
        temp=temp2;
        temp2=temp2.next;
       }
       else{
        temp.next=temp1;
         temp=temp1;
        temp1=temp1.next;
       
       }
       count++;
       
        
    }
    if(temp1!=null){
        temp.next=temp1;
    }
    return dummy2.next;
}
}