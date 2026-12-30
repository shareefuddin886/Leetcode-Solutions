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
            int ele=stk.pop();
            ListNode newnode=new ListNode(ele);
            head=newnode;
        while(!stk.isEmpty()){
              ele=stk.pop();
            ListNode nn=new ListNode(ele);
           nn.next=head;
           head=nn;
        

           
        }
        return head;
        
    }
}