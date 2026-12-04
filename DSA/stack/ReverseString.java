import java.util.*;

public class ReverseString {

    public static void Reverse(String s) {

        Stack<Character> one = new Stack<>();

        char[] ch = s.toCharArray();

        for (char num : ch) {
            one.push(num);
        }

        StringBuilder result = new StringBuilder();

        while (!one.isEmpty()) {
            result.append(one.pop());
        }

        System.out.println(result);
    }

    public static void main(String[] args) {

        String s = "madann";

        Reverse(s);
    }
}