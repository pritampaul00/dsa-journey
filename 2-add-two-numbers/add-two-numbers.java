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
import java.math.BigInteger;

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        BigInteger num1 = getNumber(l1);
        BigInteger num2 = getNumber(l2);

        BigInteger sum = num1.add(num2);

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        if (sum.equals(BigInteger.ZERO)) {
            return new ListNode(0);
        }

        while (sum.compareTo(BigInteger.ZERO) > 0) {
            int digit = sum.mod(BigInteger.TEN).intValue();
            current.next = new ListNode(digit);
            current = current.next;
            sum = sum.divide(BigInteger.TEN);
        }

        return dummy.next;
    }

    private BigInteger getNumber(ListNode node) {
        BigInteger number = BigInteger.ZERO;
        BigInteger place = BigInteger.ONE;

        while (node != null) {
            number = number.add(
                BigInteger.valueOf(node.val).multiply(place)
            );
            place = place.multiply(BigInteger.TEN);
            node = node.next;
        }

        return number;
    }
}