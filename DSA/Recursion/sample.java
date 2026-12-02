
package Recursion;

import java.util.Arrays;

public class sample {

    // 1. Fibonacci using recursion with parameters
    static void recusrionnn(int a, int b, int num) {

        if (num == 0) {
            return;
        }

        int c = a + b;

        System.out.print(a + " ");

        recusrionnn(b, c, num - 1);
    }

    // 2. Recursive print
    public static void recursivePrint(int n) {

        if (n == 0) {
            return;
        }

        System.out.println("Recursion is " + n);

        recursivePrint(n - 1);
    }

    // 3 normal recursion
    public static int Stepways(int n) {

        if (n <= 1) {
            return n;
        }
        

        int oneStep = Stepways(n - 1);
        int twoStep = Stepways(n - 2);

        int total = oneStep + twoStep;

        return total;
    }

    // Memoization
    private static long fibMemoHelper(int n, long[] memo) {

        if (n <= 1) {
            return n;
        }

        if (memo[n] != -1) {
            return memo[n];
        }

        long previous = fibMemoHelper(n - 1, memo);
        long before = fibMemoHelper(n - 2, memo);

        long result = previous + before;

        memo[n] = result;

        return result;
    }

    public static long fibonacciMemoization(int n) {

        long[] memo = new long[n + 1];

        Arrays.fill(memo, -1);

        return fibMemoHelper(n, memo);
    }

    public static void main(String[] args) {

        // Fibonacci using parameters
        recusrionnn(0, 1, 10);

        System.out.println();

        
        recursivePrint(9);

       
        int re = Stepways(5);
        System.out.println(" Recursion: " + re);

        
        long result = fibonacciMemoization(6);
        System.out.println("Memoization: " + result);
    }
}
