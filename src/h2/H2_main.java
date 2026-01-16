package h2;

public class H2_main {
    private static int[] cache = new int[1000];

    public static void main(String[] args) {

        benchmark(7);
    }

    public static void benchmark(int n) {
        long timer = System.nanoTime();
        System.out.println(fibonacci(n));
        System.out.println("Elapsed nanoseconds fibonacci:" + (System.nanoTime() - timer));

        timer = System.nanoTime();
        System.out.println(fibonacciCached(n));
        System.out.println("Elapsed nanoseconds fibonacciCached:" + (System.nanoTime() - timer));

        timer = System.nanoTime();
        System.out.println(fibonacciIterative(n));
        System.out.println("Elapsed nanoseconds (methodName):" + (System.nanoTime() - timer));

    }

    public static int fibonacci(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return (fibonacci(n - 1) + fibonacci(n - 2));

    }

    public static int fibonacciCached(int n) {
        if (n <= 1) {
            return n;
        }
        if (cache[n] != 0 && n != 0) {
            return cache[n];
        }
        cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        return cache[n];

    }

    public static int fibonacciIterative(int n) {
        if (n <= 1) {
            return n;
        }
        int prev2 = 0;
        int prev1 = 1;
        int current = 0;

        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }
}
