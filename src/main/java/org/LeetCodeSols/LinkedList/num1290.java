package org.LeetCodeSols.LinkedList;

public class num1290 {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static int getDecimalValue(ListNode head) {
        int result = 0;
        ListNode curr = head;

        while (curr != null) {
            result = result * 2 + curr.val;
            curr = curr.next;
        }

        return result;
    }
}
