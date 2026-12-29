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
    public ListNode deleteDuplicates(ListNode head) {
        Set<Integer> seen = new HashSet<>();

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (head != null) {
            if (!seen.contains(head.val)) {
                seen.add(head.val);

                tail.next = new ListNode(head.val);
                tail = tail.next;
            }

            head = head.next;
        }

        return dummy.next;
    }
}