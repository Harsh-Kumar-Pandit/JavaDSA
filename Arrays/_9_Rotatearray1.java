public class _9_Rotatearray1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int x = 3;
        int n = arr.length;
        int d = x % n;
        rotate(arr, 0, n - d - 1);
        rotate(arr, n - d, n-1);
        rotate(arr, 0, n-1);
        for (int k = 0; k < arr.length ; k++) {
            System.out.print(arr[k] + " ");
        }
    }
    public static void rotate(int[] arr, int i, int j) {
      while (i < j) {
          int temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
          i++;
          j--;
      }
    }

}
