
import java.util.*;

public class ArrayListQueue {

    int size = 0;
    ArrayList<Integer> value;

    ArrayListQueue(int size) {
        this.size = size;
        value = new ArrayList<>();
    }

    public void enque(int data) {

        if (this.value.size() == this.size) {
            System.out.println("Queue is full");
            return;
        }

        this.value.addLast(data);
    }

    public int deque() {

        if (this.value.size() == 0) {
            System.out.println("Queue is empty");
            return -1;
        }

        return this.value.removeFirst();
    }

    public int peek() {

        if (this.value.size() == 0) {
            System.out.println("Queue is empty");
            return -1;
        }

        return this.value.getFirst();
    }

    boolean isEmpty() {
        return this.value.size() == 0;
    }

    public static void main(String[] args) {

        ArrayListQueue queue = new ArrayListQueue(3);

        queue.enque(10);
        queue.enque(20);
        queue.enque(30);

        queue.enque(40);

        System.out.println("Front element: " + queue.peek());

        System.out.println("Removed: " + queue.deque());
        System.out.println("Removed: " + queue.deque());

        System.out.println("Front element: " + queue.peek());

        System.out.println("Is queue empty? " + queue.isEmpty());

        System.out.println("Removed: " + queue.deque());

        System.out.println("Is queue empty? " + queue.isEmpty());
    }
}
