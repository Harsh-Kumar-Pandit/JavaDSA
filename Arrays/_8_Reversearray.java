public class _8_Reversearray {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 5, 6, 8, 7};
        reverse(arr);
    }
    public static void reverse(int[] arr) {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}
