package org.LeetCodeSols.HashMaps;

/***
 * buckets is a fixed size array where each slot holds the head of its own singly linked list, this is separate chaining, so every key just gets routed to the bucket matching key % SIZE
 * SIZE is picked as a prime number well above typical input sizes, which keeps collisions spread out fairly evenly across buckets instead of piling onto a few of them
 * put walks the chain at the target bucket looking for a node whose key already matches, and if one turns up its val just gets overwritten in place
 * when no existing node matches, put builds a new node and drops it onto the front of that bucket's chain, which is a constant time insert regardless of how long the chain already is
 * get walks the same chain and returns the val of whichever node's key matches, or -1 once the chain runs out without a match
 * remove walks the chain while tracking prev, so once the matching node is found its neighbours can be relinked around it, with the bucket's head itself getting updated when the removed node was sitting at the front
 */

public class num706 {
    private static final int SIZE = 769;
    private final Node[] buckets;

    private class Node {
        int key;
        int val;
        Node next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    public num706() {
        buckets = new Node[SIZE];
    }

    public void put(int key, int value) {
        int index = key % SIZE;
        Node node = buckets[index];

        while (node != null) {
            if (node.key == key) {
                node.val = value;
                return;
            }
            node = node.next;
        }

        Node newNode = new Node(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
    }

    public int get(int key) {
        int index = key % SIZE;
        Node node = buckets[index];

        while (node != null) {
            if (node.key == key) {
                return node.val;
            }
            node = node.next;
        }

        return -1;
    }

    public void remove(int key) {
        int index = key % SIZE;
        Node node = buckets[index];
        Node prev = null;

        while (node != null) {
            if (node.key == key) {
                if (prev == null) {
                    buckets[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                return;
            }
            prev = node;
            node = node.next;
        }
    }
}
