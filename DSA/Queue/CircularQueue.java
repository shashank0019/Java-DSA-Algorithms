package Queue;

//circular queue using array
//1.one array location is empty --scaifice
//because to handele empty and full case
//2. front points to the mepty location befor the frist element
//3. rear points to last inserted element
//empty cond: fromt == rrear
//full cond: (rear+1)%size

//Because one location is empty an array of size N can store only N-1 elements
//Time comp:
//eneque:O(1)
//deque:O(1)
//space:O(1)

public class CircularQueue {

    int size;
    int rear;
    int front;
    int[] queue;


    //constructor =- creates a circ queue
    //initally front nd rear equal zero

    public CircularQueue(int size)
    {
        this.size = size;
        rear = 0;
        front =0;
        queue =new  int[size];
    }


    //check for if queue is full
    //queue beecomes full when the next pos of rear becomes equal to front

    public boolean isFull()
    {
        return (rear+1)%size == front;

    }


    public boolean isEmpty()
    {
        return front == rear;

    }

    //enque--insert a elemet
    //check if queue is full
    //move rear one step ahead 
    //queue[rear] = value;
    public void enqueue(int value){
        if(isFull())
        {
            System.out.println("queue is full");
            return;
        }

        rear = (rear+1)%size;
        queue[rear] = value;
        System.out.println(value+":inseerted");
        System.out.println();
    }

    //deque --delets element
    //check empty
    //move front
    //return deleted element

    public int deque()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        front = (front+1)%size;
        return queue[front];
    }

    //see whats at first() /peek()
    //return peek element without removing it

    public int front()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }

        return queue[(front+1)%size] ;
    }

    public void display(){
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return;
        }

        int i=(front+1)%size;
        do{
            System.out.println(queue[i]+" ");
            i = (i+1)%size;
        }while(i!= (rear+1)%size);
        System.out.println();

    }

    public static void main(String[] args) {
        
    }
    
}
