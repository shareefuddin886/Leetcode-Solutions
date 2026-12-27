/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { 
            this.val = val; 
        }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if(head==null) return new int[]{-1,-1};
        if(head.next==null || head.next.next==null){
            return new int[]{-1,-1};
        }
        ArrayList<Integer> list=new ArrayList<>();
        ListNode prev=head;
        ListNode temp=head.next;
        int index=2;
        while(temp.next!=null){
            if(prev.val<temp.val && temp.next.val<temp.val ||  prev.val>temp.val && temp.next.val>temp.val ){
          list.add(index);
          prev=temp;
          temp=temp.next;
          index++;
            }
            else{
                prev=temp;
                temp=temp.next;
                index++;
            }
        }
       if(list.size() < 2) return new int[]{-1,-1}; 
       int max=list.get(list.size()-1)-list.get(0);
        int min=Integer.MAX_VALUE;
        for(int i=1;i<list.size();i++){
         min=Math.min(min,list.get(i)-list.get(i-1));
        }
        
        
        return new int[] {min,max};

    }
}