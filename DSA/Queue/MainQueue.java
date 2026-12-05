
package Queue;

public class MainQueue {

    public static void main(String[] args) {

        Queueee queue = new Queueee(5);

        System.out.println("----------------------");
        System.out.println("Initially");
        System.out.println("----------------------");
        queue.display();

        System.out.println();
        System.out.println("isEmpty: " + queue.isEmpty());

        System.out.println("----------------------");
        System.out.println("Enqueue");
        System.out.println("----------------------");

        queue.Enqueue(10);
        queue.Enqueue(20);
        queue.Enqueue(30);
        queue.Enqueue(40);
        queue.Enqueue(50);

        System.out.println();
        queue.display();

        System.out.println("----------------------");
        System.out.println("First");
        System.out.println("----------------------");

        System.out.println("First element: " + queue.first());

        System.out.println("----------------------");
        System.out.println("Last");
        System.out.println("----------------------");

        System.out.println("Last element: " + queue.Last());

        System.out.println("----------------------");
        System.out.println("isFull");
        System.out.println("----------------------");

        System.out.println("isFull: " + queue.isFull());

        System.out.println("----------------------");
        System.out.println("Dequeue");
        System.out.println("----------------------");

        System.out.println("Deleted element: " + queue.Dequeue());

        System.out.println();
        queue.display();

        System.out.println("----------------------");
        System.out.println("First");
        System.out.println("----------------------");

        System.out.println("First element: " + queue.first());

        System.out.println("----------------------");
        System.out.println("Last");
        System.out.println("----------------------");

        System.out.println("Last element: " + queue.Last());

        System.out.println("----------------------");
        System.out.println("Enqueue");
        System.out.println("----------------------");

        queue.Enqueue(60);

        System.out.println();
        queue.display();

        System.out.println("----------------------");
        System.out.println("Dequeue");
        System.out.println("----------------------");

        System.out.println("Deleted element: " + queue.Dequeue());
        System.out.println();
        queue.display();

        System.out.println("----------------------");
        System.out.println("isEmpty");
        System.out.println("----------------------");

        System.out.println("isEmpty: " + queue.isEmpty());

    }
}

