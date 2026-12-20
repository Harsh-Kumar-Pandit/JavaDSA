public class FibonacciSeriesOfNth {
    public static void main(String[] args) {
        System.out.println(fibonacci(6));
    }

    static int fibonacci(int n) {

        //base condition
        if (n < 2) {
            return n;//because at 1st and 0th value(1 and 0);
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
