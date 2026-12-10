package DSA.Collections;

public abstract class DemoGeneric {


    public static void main(String[] args) {
        Box<Integer> Box = new Box<Integer>(10);
        int value = Box.get();
        System.out.println(value);
       // Box.set("king");
        Box<String> myBox = new Box<String>("king");
        String val = myBox.get();
        System.out.println(val);

        
    }
    
}

