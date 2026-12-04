package Queue;

public class Queueee {

    int size;
    int front ;
    int rear ;
    int [] queue;

    Queueee(int size)
    {
        this.size = size;
        queue = new int[size];
        front =-1;
        rear = -1;
    }

    //enque

    public void Enqueue(int value)
    {
        if(isFull()){
            System.out.println("Queue i sfull");
            return;
        }
        rear++;
        queue[rear] = value;
        System.out.println(value+" Inserted");
    }

    public int Dequeue(){
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        front++;
        return queue[front];
    }

    public boolean isEmpty(){
        return front == rear;

    }

    public boolean isFull(){
        return rear == size-1;

    }


    public int first()
    {
         if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[front+1];

    }

    

    public int Last()
    {
         if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[rear];

    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Front");
        for(int i =front+1;i<=rear;i++)
        {
            System.out.println(queue[i]);
        }
        System.out.println("Rear");

    }





    
}
