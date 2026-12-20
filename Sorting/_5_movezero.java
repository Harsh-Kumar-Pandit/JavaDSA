public class _5_movezero {
    public static void main(String[] args) {
        int[] arr = {2,0,0, 3,0 , 4,0, 1 ,6, 0, 5, 8,9,0};
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapcount = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] == 0) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapcount = true;
                }
            }
            if (swapcount == false) break;
        }
        print(arr);
    }
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}
//this is not good way more optimized two pointer