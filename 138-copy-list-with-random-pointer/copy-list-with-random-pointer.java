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
    public Node copyRandomList(Node head) {
        HashMap<Node,Node> map=new HashMap<>();
        Node dummy=new Node(-1);
        
        Node temp=head;
        Node temp2=dummy;
        while(temp!=null){
            Node nn=new Node(temp.val);
            temp2.next=nn;
            temp2=nn;
            map.put(temp,nn);
            temp=temp.next;

        }

        temp=head;
        temp2=dummy.next;
        while(temp!=null){
            Node conn=temp.random;
            temp2.random=map.get(conn);
            temp=temp.next;
            temp2=temp2.next;
        }
        return dummy.next;
    }
}