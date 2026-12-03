import java.util.Arrays;

public class Tenchar {

    public char[] printStartingCapital(char[] arr) {

        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            if (i == 0 || arr[i - 1] == ' ') {

                arr[j] = Character.toUpperCase(arr[i]);
                j++;

            }
        }

        return Arrays.copyOf(arr, j);
    }

    public static void main(String[] args) {

        char[] arr = {'r','a','h','u','l',' ','d','r','a','v','i','d'};

        Tenchar ten = new Tenchar();

        char[] one = ten.printStartingCapital(arr);

        System.out.println(Arrays.toString(one));
    }
}