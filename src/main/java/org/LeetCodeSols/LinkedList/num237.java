package org.LeetCodeSols.LinkedList;

/***
 * the function is only ever handed the node that needs to be deleted, not the head of the list, so there's no way to walk backwards and unlink it the normal way
 * since nothing external is holding onto node itself after this call, node doesn't actually have to be removed from the list, it just has to stop looking like the value it used to hold
 * copying node.next.val into node.val overwrites node with whatever value the next node was holding, so node now represents that next node instead of itself
 * node.next is then pointed at node.next.next, skipping over the node whose value just got copied, since that node has effectively been absorbed into node
 * the net effect is identical to deleting node from the list, even though the object removed from the chain is actually the one originally sitting right after it
 */

public class num237 {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
