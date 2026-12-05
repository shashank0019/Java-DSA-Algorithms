
package Queue;

public class MainCircularQueue {

    public static void main(String[] args) {

        CircularQueue queue = new CircularQueue(7);

        System.out.println("----------------------");
        System.out.println("Initially");
        System.out.println("----------------------");
        queue.display();

        System.out.println();
        System.out.println("isEmpty: " + queue.isEmpty());

        System.out.println("----------------------");
        System.out.println("Enqueue");
        System.out.println("----------------------");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);

        System.out.println("current queue elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("First");
        System.out.println("----------------------");

        System.out.println("First element: " + queue.front());

        

        System.out.println("----------------------");
        System.out.println("isFull");
        System.out.println("----------------------");

        System.out.println("isFull: " + queue.isFull());

        System.out.println("----------------------");
        System.out.println("Enqueue");
        System.out.println("----------------------");

        queue.enqueue(70);//full

        System.out.println("----------------------");
        System.out.println("Dequeue");
        System.out.println("----------------------");

        System.out.println("Deleted element: " + queue.deque());
        System.out.println("Deleted element: " + queue.deque());
        //cureent queue 30 40 50

        System.out.println();
        queue.display();

        System.out.println("----------------------");
        System.out.println("First");
        System.out.println("----------------------");

        System.out.println("First element: " + queue.front());//30

        System.out.println("----------------------");
        System.out.println("Enqueue");
        System.out.println("----------------------");

        queue.enqueue(70);
        queue.enqueue(80);

        System.out.println("queue elemets are");
        queue.display();

        System.out.println("----------------------");
        System.out.println("First");
        System.out.println("----------------------");

        System.out.println("First element: " + queue.front());//30

        

       

        

    }
}
