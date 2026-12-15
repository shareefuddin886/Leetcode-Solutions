/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int lenA=0;
        ListNode tempA=headA;
        while(tempA!=null){
            tempA=tempA.next;
            lenA++;
        }
        int lenB=0;
        ListNode  tempB=headB;
        
        while(tempB!=null){
            tempB=tempB.next;
            lenB++;
        }
        tempA=headA;
        tempB=headB;
       int minlen=Math.min(lenA,lenB);
        if(lenA>lenB){
            for(int i=0;i<lenA-lenB;i++){
             tempA=tempA.next;
            }
        }
        else{
            for(int i=0;i<lenB-lenA;i++){
             tempB=tempB.next;
            }
        }


  for(int i=0;i<minlen;i++){
    if(tempA==tempB){
        return tempA;
    }
    tempA=tempA.next;
    tempB=tempB.next;
  }
 return null;
    }
}