package stack.leetcode;


class MinStack {

    int top;
    int[] stack;
    int[] minStack;
    int size;

    public MinStack() {
        size = 30000;
        top = -1;

        stack = new int[size];
        minStack = new int[size];
    }

    public void push(int value) {
        top++;

        stack[top] = value;

        if (top == 0) {
            minStack[top] = value;
        } else {
            minStack[top] = Math.min(value, minStack[top - 1]);
        }
    }

    public void pop() {
        top--;
    }

    public int top() {
        return stack[top];
    }

    public int getMin() {
        return minStack[top];
    }
     public static void main(String[] args) {

        MinStack obj = new MinStack();

        // Example 1

        obj.push(-2);
        obj.push(0);
        obj.push(-3);

        System.out.println("Minimum: " + obj.getMin());

        obj.pop();

        System.out.println("Top: " + obj.top());

        System.out.println("Minimum: " + obj.getMin());

        // Additional operations

        obj.push(1);
        System.out.println("Top: " + obj.top());

        obj.push(-5);
        System.out.println("Minimum: " + obj.getMin());

        obj.pop();
        System.out.println("Top: " + obj.top());

        System.out.println("Minimum: " + obj.getMin());
    }
    
}
