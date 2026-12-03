package org.LeetCodeSols.Stacks;

import java.util.LinkedList;
import java.util.Queue;

/***
 * queue holds every element currently on the stack, kept in an order where the most recently pushed element always sits at the front, acting like the top of a stack
 * push first adds x onto the back of queue like a normal enqueue, then rotates everything that was already sitting in queue around it one element at a time, moving each of those older elements from the front to the back
 * after that rotation finishes, x has worked its way up to the front of queue, since every element that existed before it got shifted behind it in the process
 * pop just removes whatever sits at the front of queue, which is always the most recently pushed element thanks to the rotation push already did
 * top mirrors pop but only peeks at the front instead of removing it, handing back the current top of the stack without disturbing queue
 * empty reports whether queue has anything left in it, which is exactly whether the stack itself still has elements on it
 */

public class num225 {
    private Queue<Integer> queue;

    public num225() {
        queue = new LinkedList<>();
    }

    public void push(int x) {
        queue.add(x);
        int size = queue.size();
        while (size > 1) {
            queue.add(queue.remove());
            size--;
        }
    }

    public int pop() {
        return queue.remove();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
