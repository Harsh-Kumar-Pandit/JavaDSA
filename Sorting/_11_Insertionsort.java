public class _11_Insertionsort {
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 7, 2 ,1, 4, 7, 9};
        for (int i = 1; i < arr.length ; i++) {
            int j = i;
            while (j >= 0 && arr[j - 1] > arr[j]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
            }
        }
        print(arr);
    }
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}
