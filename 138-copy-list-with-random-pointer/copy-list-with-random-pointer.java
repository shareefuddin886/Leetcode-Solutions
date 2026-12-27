/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {

    public Node DeepCopy(Node head){
        Node dummy=new Node(-1);
        
        Node temp=head;
        Node temp2=dummy;
        while(temp!=null){
            Node nn=new Node(temp.val);
            temp2.next=nn;
            temp2=nn;
         
            temp=temp.next;

    }
     return dummy.next;
    }
    public Node AlterConnection(Node head,Node head2){
        Node dummy=new Node(-1);
        Node temp=dummy;
        while(head!=null && head2!=null){
            temp.next=head;
            temp=head;
            head=head.next;
            temp.next=head2;
            temp=head2;
            head2=head2.next;
        }
        return dummy.next;
    }
        public void RandomConnection(Node temp1, Node temp2) {
        while (temp1 != null && temp2 != null) {
            if (temp1.random == null) {
                temp2.random = null;
            } else {
                temp2.random = temp1.random.next;
            }
            // Advance on EVERY iteration, not just inside else!
            temp1 = temp1.next.next;
            if (temp2.next != null) {
                temp2 = temp2.next.next;
            }
        }
    }

    public Node Split(Node head){
        Node dummy1=new Node(-1);
        Node temp1=dummy1;
        Node dummy2=new Node(-2);
        Node temp2=dummy2;
        Node temp=head;
        while(temp!=null){
            temp1.next=temp;
            temp1=temp;
            temp=temp.next;

            temp2.next=temp;
            temp2=temp;
            temp=temp.next;
        }
        temp1.next=null;
        return dummy2.next;
    }
    public Node copyRandomList( Node head){
        //Step 1 creating a deep copy
       Node head2=DeepCopy(head);
       // step 2 : Alternative connections
       Node head3=AlterConnection( head, head2);
      // step 3 : Assigning random connections
       RandomConnection(head3,head2);
       // step 4 : split the list
       Node result=Split(head3);
       return result;
    }
}