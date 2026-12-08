package org.LeetCodeSols.LinkedList;

public class num430 {
    public static class Node {
        public int val;
        public Node prev;
        public Node next;
        public Node child;
    }

    public static Node flatten(Node head) {
        flattenDFS(head);
        return head;
    }

    private static Node flattenDFS(Node head) {
        Node curr = head;
        Node last = head;

        while (curr != null) {
            Node next = curr.next;

            if (curr.child != null) {
                Node childLast = flattenDFS(curr.child);

                curr.next = curr.child;
                curr.child.prev = curr;
                curr.child = null;

                if (next != null) {
                    childLast.next = next;
                    next.prev = childLast;
                }

                last = childLast;
            } else {
                last = curr;
            }

            curr = next;
        }

        return last;
    }
}
