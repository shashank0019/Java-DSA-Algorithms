

import java.util.Stack;

public class Postfix {

    public static void PosttoExp(char[] arr)
    {
       Stack<Integer> stack = new Stack<>();


       for(char ch :arr)
       {
        if(ch>='0' && ch<='9')
        {
            stack.push(ch -'0');
        }else{
        int b = stack.pop();
        int a = stack.pop();
        int result =0;
        switch (ch) {
            case '+':
                result = a+b; 
                break;
            case '-':
                result = a-b; 
                break;
            case '*':
                result = a*b; 
                break;
            case '/':
                result = a/b; 
                break;
        
            default:
                break;
        }
        stack.push(result);


        }
       }
       System.out.println(stack.pop());
    }


    public static void main(String[] args) {

        char [] arr ={'2','3','1','*','+','9','-'};
        PosttoExp(arr);
        
        
    }
    
}
