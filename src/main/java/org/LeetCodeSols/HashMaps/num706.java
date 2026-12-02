package org.LeetCodeSols.HashMaps;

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
