public class _10_KthLargest {
    public static void main(String[] args) {
        int[] arr = {1,5, 2, 5, 7, 3, 8, 9, 0};
        int n = arr.length;
        int k = 4;
        int m = 0;
        for (int i = 0; i < k; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = i; j < n ; j++) {
                if (arr[j] < min) {
                    min = arr[j];
                    m = j;
                }
            }

            int temp = arr[i];
            arr[i] = min;
            arr[m] = temp;
        }
        System.out.print(arr[k - 1]);
    }
}
