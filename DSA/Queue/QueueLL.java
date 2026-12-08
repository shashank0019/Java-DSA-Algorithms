package Queue;
//queue implementation using libked list
//Insertion --rear
//deleteion -- front
//Time complexity
//enqueue, deque, peek, isEmpty --O(1)
//display --O(n)

//spcae complexity
//O(n)
public class QueueLL {
  

    Node front;
    Node rear;
    

    QueueLL(

    )
    {
        
        front =null;
        rear = null;
        
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return front == null;
    }


    //enqueue - insert
    public void enqueue(int value)
    {
        Node current= new Node(value);
        if(isEmpty())
        {
            front =  current;
            rear = current;

        }else{
            rear.next = current;
            rear = current;

        }
        System.out.println(value+":Inserted");
    }

   public  int dequeue(){
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;

        }
        int value = front.data;
        front= front.next;
        //if queue is empty rear also should be null
        if(front == null)//queue is empty
            {
                rear = null;//to etablish gc
                
    }
    return value;
}
// peek - returns first element without deleting
public int peek() {

    if (isEmpty()) {
        System.out.println("Queue is empty");
        return -1;
    }

    return front.data;
}

public void display()
{
    Node temp = front;
    if(isEmpty())
    {
        System.out.println("queue is empty");
        return;
    }
    while(temp!= null)
    {
        System.out.print("Front-->");
        System.out.print(temp.data);
        if(temp.next != null){
            System.out.print("-->");
        }
        temp = temp.next;
        

    }
    System.out.println("<--Rear");
}
}