package org.LeetCodeSols.LinkedList;

public class num622 {
    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private final int capacity;
    private int size;
    private Node head;
    private Node tail;

    public num622(int k) {
        capacity = k;
        size = 0;
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }

        Node node = new Node(value);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }

        size++;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }

        head = head.next;
        if (head == null) {
            tail = null;
        }

        size--;
        return true;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }

        return head.val;
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }

        return tail.val;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}
