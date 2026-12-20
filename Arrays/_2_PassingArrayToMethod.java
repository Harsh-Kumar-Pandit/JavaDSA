public class _2_PassingArrayToMethod {
    public static void main(String[] args) {
//        int x = 10;
        int[] x = {1, 2, 3, 4, 5, 6};
        change(x);
        System.out.println(x[1]);
    }
    public static void change(int[] x) {
        x[1] = 20;//change
//        x = 20;//doesn't change
    }
}
