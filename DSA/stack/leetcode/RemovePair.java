

import java.util.Stack;

public class RemovePair {


    public static Stack<Character>RemovePair(char[] arr)
    {
        Stack<Character> stack = new Stack<>();
        for(char ch :arr){
            if(!stack.isEmpty() && ch ==stack.peek()){
                stack.pop();
            }else{
                stack.push(ch);
            }
        }
       return stack;
    }

   public static void main(String[] args) {

    char[] arr = {'a', 'b', 'b', 'a', 'c', 'a'};

    Stack<Character> result = RemovePair(arr);

    System.out.println(result);
}
    
}
