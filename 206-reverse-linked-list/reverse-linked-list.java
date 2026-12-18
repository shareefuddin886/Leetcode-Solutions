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
    public ListNode reverseList(ListNode head) {
        if(head==null) return head;
        ArrayList<ListNode> list=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            list.add(temp);
            temp=temp.next;
        }
        for(int i=list.size()-1;i>=1;i--){
          ListNode node=list.get(i);
          ListNode node2=list.get(i-1);
          node.next=node2;
        }
        ListNode node=list.get(0);
        node.next=null;
        return list.get(list.size()-1);
    }

}