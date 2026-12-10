package org.LeetCodeSols.HashMaps;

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
