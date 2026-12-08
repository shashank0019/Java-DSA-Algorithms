package Queue;

public class MainQueueLL {

    public static void main(String[] args) {

        QueueLL queue = new QueueLL();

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

        System.out.println("Current queue elements");
        queue.display();

        System.out.println("----------------------");
        System.out.println("First");
        System.out.println("----------------------");

        System.out.println("First element: " + queue.peek());

        System.out.println("----------------------");
        System.out.println("Dequeue");
        System.out.println("----------------------");

        System.out.println("Deleted element: " + queue.dequeue());
        

        System.out.println();
        System.out.println("Current queue elements");
        queue.display();

        System.out.println("Deleted element: " + queue.dequeue());
        System.out.println("Deleted element: " + queue.dequeue());
        System.out.println("Deleted element: " + queue.dequeue());
        System.out.println("Deleted element: " + queue.dequeue());


         System.out.println("Current queue elements");
        queue.display();


        System.out.println("----------------------");
        System.out.println("isEmpty");
        System.out.println("----------------------");

        System.out.println("isEmpty: " + queue.isEmpty());

        System.out.println("Deleted element: " + queue.dequeue());//-1


        System.out.println("----------------------");
        System.out.println("First");
        System.out.println("----------------------");

        System.out.println("First element: " + queue.peek());
        
         System.out.println("Current queue elements");
        queue.display();

        
    }
}