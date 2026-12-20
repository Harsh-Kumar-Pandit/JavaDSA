public class _Merge2sortedarray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5};
        int[] arr1 = {5, 6, 8, 9, 10};
        int[] result = merge(arr, arr1);
        for (int i = 0; i < result.length ; i++) {
            System.out.print(result[i] + " ");
        }
    }
    public static int[] merge(int[] arr, int[] arr1) {
        int[] ans = new int[arr.length + arr1.length];
        int i = 0; int j = 0; int k = 0;
        int n = arr.length;
        int m = arr1.length;
        for (; i < n && j < m; ) {
            if (arr[i] < arr1[j]) {
                ans[k++] = arr[i++];
            } else {
                ans[k++] = arr1[j++];
            }
        }

        //second loop for left over arr_i
        for (; i < n; i++) {
            ans[k++] = arr[i];
        }
        //second loop for left over arr1_j
        for (; j < m; j++) {
            ans[k++] = arr1[j];
        }
        return ans;
    }
}
