
package DSA.Collections;

import java.util.ArrayList;
import java.util.Stack;

public class ArrayListt {


    public static void StackArray(int[] vo)
    {
        Stack<String> stack = new Stack<>();

        for(String one:vo)
        {
            stack.push(one);
        }

        while(!stack.isEmpty())
        {
            String value = stack.pop();
            System.out.println(value);

        }
        
    }

   

    public static void main(String[] args) {

        ArrayList<String> vo = new ArrayList<>();

        vo.add("sachin");
        vo.add("harsha");
        vo.add("shreyas");
        vo.addFirst("king");
        vo.addLast("maker");
        System.out.println("---------normal--------");
        for(int i =0;i<vo.size();i++)
        {
            String name = vo.get(i);
            System.out.println(name);
        }
        vo.removeFirst();
        vo.removeLast();
        System.out.println("--------After remove---------");
        for(int i =0;i<vo.size();i++)
        {
            String name = vo.get(i);
            System.out.println(name);
        }

        if(vo.contains("sachin")){
            System.out.println("true");
        }
        StackArray();


        
    }
}
