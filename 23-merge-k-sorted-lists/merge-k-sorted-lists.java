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

    public ListNode merge(ListNode h1, ListNode h2) {

        ListNode dummy = new ListNode(-1);
        ListNode temp1 = h1;
        ListNode temp2 = h2;
        ListNode temp = dummy;
        while (temp1 != null && temp2 != null) {
            if (temp1.val <= temp2.val) {
                temp.next = temp1;
                temp = temp1;
                temp1 = temp1.next;
            } else {
                temp.next = temp2;
                temp = temp2;
                temp2 = temp2.next;
            }
        }
        if (temp1 == null) {
            temp.next = temp2;
        } else {
            temp.next = temp1;
        }
        return dummy.next;
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0)
            return null;
        ArrayList<ListNode> list = new ArrayList<>();
        ArrayList<ListNode> list2 = new ArrayList<>();

        for (ListNode ele : lists) {
            list.add(ele);
        }

        while (list.size() + list2.size() > 1) {
            while (list.size() > 1) {

                ListNode h1 = list.get(list.size() - 1);
                ListNode h2 = list.get(list.size() - 2);
                list.remove(list.size() - 1);
                list.remove(list.size() - 1);
                ListNode c = merge(h1, h2);
                list2.add(c);
            }

            if (list.size() == 1) {
                list2.add(list.remove(0));

            }
            while (list2.size() > 1) {

                ListNode h1 = list2.get(list2.size() - 1);
                ListNode h2 = list2.get(list2.size() - 2);
                list2.remove(list2.size() - 1);
                list2.remove(list2.size() - 1);
                ListNode c = merge(h1, h2);
                list.add(c);
            }
            if (list2.size() == 1) {
                list.add(list2.remove(0));

            }

        }
        if (list.size() > 0)

        {
            return list.get(0);
        }
        return list2.get(0);
    }
}
