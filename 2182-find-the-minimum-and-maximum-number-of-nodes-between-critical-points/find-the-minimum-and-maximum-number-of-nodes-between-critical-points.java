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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if(head==null) return new int[]{-1,-1};
        if(head.next==null || head.next.next==null){
            return new int[]{-1,-1};
        }
        int prevcrit=0;
        int firstcrit=0;
        ListNode temp=head.next;
        ListNode prev=head;

        int index=2;
        while(temp.next!=null){
          if(prev.val<temp.val && temp.next.val<temp.val ||  prev.val>temp.val && temp.next.val>temp.val ){
             prev=temp;
                temp=temp.next;
                firstcrit=index;
                prevcrit=index;
                index++;
                break;
          
          }
          else{
             
                prev=temp;
                temp=temp.next;
                index++;
            
          }

        }

     int max=Integer.MIN_VALUE;
     int min=Integer.MAX_VALUE;
    while(temp.next!=null){
          if(prev.val<temp.val && temp.next.val<temp.val ||  prev.val>temp.val && temp.next.val>temp.val ){
                prev=temp;
                temp=temp.next;
                min=Math.min(min,index-prevcrit);
                
                prevcrit=index;
                index++;
            
          
          }
          else{
             
                prev=temp;
                temp=temp.next;
                index++;
            
          }


      ;

    }
     if (min == Integer.MAX_VALUE) {
            return new int[]{-1, -1};
        }
    max=  prevcrit-firstcrit;
      return new int[] {min,max};
}
}
