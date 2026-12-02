public class Two {

    public static int countCharacters(char[] nums, char key) {

        int count = 0;
        key = Character.toLowerCase(key);

        for (int i = 0; i < nums.length; i++) {

            char ch = Character.toLowerCase(nums[i]);

            if (ch == key) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        

        char[] arr = {'a', 'b', 'c', 'A', 'd', 'a'};
        char c = 'a';

        int re = countCharacters(arr, c);
        

        System.out.println(re);
    }
}