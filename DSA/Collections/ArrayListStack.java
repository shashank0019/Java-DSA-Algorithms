import java.util.*;

public class ArrayListStack {

    ArrayList<Integer> values;
    int size = 0;

    ArrayListStack(int size) {
        this.size = size;
        values = new ArrayList<Integer>();
    }

    public void push(int data) {

        if (this.values.size() == this.size) {
            System.out.println("Stack is full");
            return;
        }

        this.values.addLast(data);
    }

    public int pop() {

        if (this.values.size() == 0) {
            System.out.println("Stack is empty");
            return -1;
        }

        return this.values.removeLast();
    }

    public int peek() {

        if (this.values.size() == 0) {
            System.out.println("Stack is empty");
            return -1;
        }

        return this.values.getLast();
    }

    boolean isEmpty() {
        return (this.values.size() == 0);
    }

    public static void main(String[] args) {

        ArrayListStack stack = new ArrayListStack(3);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.push(40);

        System.out.println("Top element: " + stack.peek());

        System.out.println("Removed: " + stack.pop());
        System.out.println("Removed: " + stack.pop());

        System.out.println("Top element: " + stack.peek());

        System.out.println("Is stack empty? " + stack.isEmpty());

        System.out.println("Removed: " + stack.pop());
        
        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}
