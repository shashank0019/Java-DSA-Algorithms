
import java.util.*;

public class LeftRightMove {

    public static Stack<Integer> LeftRightexplo(int[] arr) {

        Stack<Integer> stack = new Stack<>();

        for (int num : arr) {

            boolean alive = true;

            while (!stack.isEmpty() && stack.peek() > 0 && num < 0) {

                if (stack.peek() < Math.abs(num)) {
                    stack.pop();
                }
                else if (stack.peek() == Math.abs(num)) {
                    stack.pop();
                    alive = false;
                    break;
                }
                else {
                    alive = false;
                    break;
                }
            }

            if (alive) {
                stack.push(num);
            }
        }

        return stack;
    }

    public static void main(String[] args) {

        int[] arr = {8, -8};

        Stack<Integer> result = LeftRightexplo(arr);

        System.out.println(result);
    }
}
