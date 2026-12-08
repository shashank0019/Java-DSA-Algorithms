
package Queue;

public class DEQueue {

    int front;
    int rear;
    int size;
    int[] deque;

    public DEQueue(int size) {
        this.size = size;
        rear = -1;
        front = -1;
        deque = new int[size];
    }

    // Check empty
    public boolean isEmpty() {
        return front == -1;
    }

    // Check full
    public boolean isFull() {
        return (front == 0 && rear == size - 1)
                || (front == rear + 1);
    }

    // Insert from front
    public void insertFront(int value) {

        if (isFull()) {
            System.out.println("Deque is overflow");
            return;
        }

        if (front == -1) {
            front = rear = 0;
        }
        else if (front == 0) {
            front = size - 1;
        }
        else {
            front--;
        }

        deque[front] = value;
        System.out.println(value + ": Inserted at front");
    }

    // Insert from rear
    public void insertRear(int value) {

        if (isFull()) {
            System.out.println("Deque is overflow");
            return;
        }

        if (front == -1) {
            front = rear = 0;
        }
        else if (rear == size - 1) {
            rear = 0;
        }
        else {
            rear++;
        }

        deque[rear] = value;
        System.out.println(value + ": Inserted at rear");
    }

    // Delete from front
    public int DeleteFront() {

        if (isEmpty()) {
            System.out.println("Deque is underflow");
            return -1;
        }

        int value = deque[front];

        if (front == rear) {
            front = rear = -1;
        }
        else if (front == size - 1) {
            front = 0;
        }
        else {
            front++;
        }

        return value;
    }

    // Delete from rear
    public int DeleteRear() {

        if (isEmpty()) {
            System.out.println("Deque is underflow");
            return -1;
        }

        int value = deque[rear];

        if (front == rear) {
            front = rear = -1;
        }
        else if (rear == 0) {
            rear = size - 1;
        }
        else {
            rear--;
        }

        return value;
    }

    // Display
    public void display() {

        if (isEmpty()) {
            System.out.println("Deque is empty");
            return;
        }

        int i = front;

        System.out.print("Front --> ");

        while (true) {

            System.out.print(deque[i]);

            if (i == rear) {
                break;
            }

            System.out.print(" --> ");

            i = (i + 1) % size;
        }

        System.out.println(" <-- Rear");
    }
}
