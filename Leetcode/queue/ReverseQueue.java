package Leetcode.queue;
import java.util.*;

public class ReverseQueue {

    public static Queue<Integer> reverseK(Queue<Integer> q, int k) {

        Stack<Integer> stack = new Stack<>();

        // Step 1: Push first k elements into stack
        for (int i = 0; i < k; i++) {
            stack.push(q.poll());
        }

        // Step 2: Pop from stack and add to queue
        while (!stack.isEmpty()) {
            q.offer(stack.pop());
        }

        // Step 3: Move remaining elements to rear
        int remaining = q.size() - k;

        for (int i = 0; i < remaining; i++) {
            q.offer(q.poll());
        }

        return q;
    }

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        // Input
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);

        int k = 3;

        System.out.println("Original Queue: " + q);

        Queue<Integer> result = reverseK(q, k);

        System.out.println("Reversed Queue: " + result);
    }
}
