package DSA.Collections;

public class pair<K,V> {
    private  K key;

    private V value;

    public pair(K key,V value)
    {
        this.key = key;
        this.value = value;
    }

    public K getKey()
    {
        return key;
    }
    public V getValue()
    {
        return value;
    }
     public void set(V newValue){
        this.value = value;
     }
     public boolean isEmpty(){
        boolean empty = (value == null);
        return empty;
     }

    
    
}
