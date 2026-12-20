public class _10_Missinginarray {
    public static void main(String[] args) {
        int[] arr = {3, 0, 1};
        int miss = missing(arr);
        System.out.println(miss);
    }
    public static int missing(int[] arr) {
        long n = arr.length;
        long sum = n * (n + 1) / 2;
        long arraysum = 0;
        for (int i = 0; i < arr.length ; i++) {
            arraysum = arraysum + arr[i];
        }
        long missing = sum - arraysum;
        return (int)missing;
    }
}
