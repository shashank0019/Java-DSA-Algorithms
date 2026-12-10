package DSA.Collections;

public class Box<T> {
    private T value;

    public Box(T value)
    {
        this.value = value;
    }

    public T get()
    {
        return value;
    }
     public void set(T newValue){
        this.value = value;
     }
     public boolean isEmpty(){
        boolean empty = (value == null);
        return empty;
     }

     public String toString()
     {
        String des = "Box["+value+"]";
        return des;
     }

    
}
