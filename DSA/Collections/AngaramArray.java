
import java.util.HashMap;

public class AngaramArray {

    public static boolean isAnagram() {

        String s = "kingmaker";
        String l = "manmakerr";

        boolean isFound = true;

        if (s == null || l == null) {
            return false;
        }

        if (s.length() != l.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // First string: Increase character frequency
        for (int i = 0; i < s.length(); i++) {

            Character ch = s.charAt(i);

            if (map.containsKey(ch)) {
                int current = map.get(ch);
                current++;
                map.put(ch, current);
            } else {
                map.put(ch, 1);
            }
        }

        // Second string: Decrease character frequency
        for (int i = 0; i < l.length(); i++) {

            Character ch = l.charAt(i);

            if (map.containsKey(ch)) {
                int current = map.get(ch);
                current--;
                map.put(ch, current);
            } else {
                isFound = false;
                break;
            }
        }

        // Check whether all frequencies are zero
        for (Character ch : map.keySet()) {

            if (map.get(ch) != 0) {
                isFound = false;
                break;
            }
        }

        return isFound;
    }

    public static void main(String[] args) {

        boolean b = isAnagram();
        System.out.println(b);
    }
}
