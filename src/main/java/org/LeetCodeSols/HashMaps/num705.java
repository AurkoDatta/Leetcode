package org.LeetCodeSols.HashMaps;

/***
 * buckets is a fixed size array where each slot holds the head of its own singly linked list, this is separate chaining, so every key just gets routed to the bucket matching key % SIZE
 * SIZE is picked as a prime number well above typical input sizes, which keeps collisions spread out fairly evenly across buckets instead of piling onto a few of them
 * add walks the chain at the target bucket looking for a node whose key already matches, and if one turns up the call just returns since that key is already in the set
 * when no existing node matches, add builds a new node and drops it onto the front of that bucket's chain, which is a constant time insert regardless of how long the chain already is
 * contains walks the same chain and returns true the moment a node's key matches, or false once the chain runs out without a match
 * remove walks the chain while tracking prev, so once the matching node is found its neighbours can be relinked around it, with the bucket's head itself getting updated when the removed node was sitting at the front
 */

public class num705 {
    private static final int SIZE = 769;
    private final Node[] buckets;

    private class Node {
        int key;
        Node next;

        Node(int key) {
            this.key = key;
        }
    }

    public num705() {
        buckets = new Node[SIZE];
    }

    public void add(int key) {
        int index = key % SIZE;
        Node node = buckets[index];

        while (node != null) {
            if (node.key == key) {
                return;
            }
            node = node.next;
        }

        Node newNode = new Node(key);
        newNode.next = buckets[index];
        buckets[index] = newNode;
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

    public boolean contains(int key) {
        int index = key % SIZE;
        Node node = buckets[index];

        while (node != null) {
            if (node.key == key) {
                return true;
            }
            node = node.next;
        }

        return false;
    }
}
