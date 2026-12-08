
package Queue;

public class MainDEqueue {

    public static void main(String[] args) {

        DEQueue queue = new DEQueue(5);

        System.out.println("----------------------");
        System.out.println("Initially");
        System.out.println("----------------------");

        queue.display();

        System.out.println("isEmpty: " + queue.isEmpty());

        System.out.println("----------------------");
        System.out.println("Insert Rear");
        System.out.println("----------------------");

        queue.insertRear(10);
        queue.insertRear(20);
        queue.insertRear(30);

        System.out.println("Current deque elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("Insert Front");
        System.out.println("----------------------");

        queue.insertFront(5);
        queue.insertFront(1);

        System.out.println("Current deque elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("isFull");
        System.out.println("----------------------");

        System.out.println("isFull: " + queue.isFull());

        System.out.println("----------------------");
        System.out.println("Insert Rear");
        System.out.println("----------------------");

        queue.insertRear(40); // Overflow

        System.out.println("----------------------");
        System.out.println("Delete Front");
        System.out.println("----------------------");

        System.out.println("Deleted element: " + queue.DeleteFront());
        System.out.println("Deleted element: " + queue.DeleteFront());

        System.out.println("Current deque elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("Delete Rear");
        System.out.println("----------------------");

        System.out.println("Deleted element: " + queue.DeleteRear());

        System.out.println("Current deque elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("Insert Rear");
        System.out.println("----------------------");

        queue.insertRear(40);
        queue.insertRear(50);

        System.out.println("Current deque elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("Delete Rear");
        System.out.println("----------------------");

        System.out.println("Deleted element: " + queue.DeleteRear());

        System.out.println("Current deque elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("Final Status");
        System.out.println("----------------------");

        System.out.println("isEmpty: " + queue.isEmpty());
        System.out.println("isFull: " + queue.isFull());

        queue.display();
    }
}
