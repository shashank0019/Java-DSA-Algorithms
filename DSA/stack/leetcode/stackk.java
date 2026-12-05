
package stack.leetcode;

import java.util.Stack;

public class stackk {

    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        char[] ch = s.toCharArray();

        for (char num : ch) {

            if (num == '(' || num == '{' || num == '[') {

                stack.push(num);

            } else {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((num == ')' && top != '(') ||
                    (num == '}' && top != '{') ||
                    (num == ']' && top != '[')) {

                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        stackk obj = new stackk();

        String s = "{[]}";

        System.out.println(obj.isValid(s));
    }
}
