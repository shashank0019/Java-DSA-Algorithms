package LinkedList;

public class StackLL {

    NNode top;
    StackLL()
    {
        top = null;
    }


    public void push(int value)
    {
        NNode newNode = new NNode(value);

        newNode.next = top;
        top = newNode;
        System.out.println(value+ " pushed");
    }

    //pop

    public int pop()
    {

        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;
        }
        int value = top.data;
        top = top.next;
        return value; 
    }


    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;

        }

        return top.data;
    }


    //peek at position

    public int peek(int position)
    {
        if(position<=0)
{
    System.out.println("invalid position");
    return -1;
}  
NNode temp = top;
int count =1;
while(temp!= null && count<position)
{
    temp = temp.next;
    count++;
    }

    if(temp == null)
    {
        System.out.println("position not exist");
        return-1;
    }

    return temp.data;



    }

    public boolean isEmpty()
    {
        return top == null;
    }
   //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return;

        }

        System.out.println("Top");
        NNode temp = top;
        while(temp!= null){
            System.out.println("|"+temp.data+"|");
            temp = temp.next;
        }
    }


    
}
