public class _4_Reverese_order {
        public static void main(String[] args) {
            int[] arr = {2, 3, 4,1 ,6, 5, 8,9,0};
            int n = arr.length;

            for (int i = 0; i < n - 1; i++) {
                boolean swapcount = false;
                for (int j = 0; j < arr.length - i - 1; j++) {
                    if (arr[j] < arr[j + 1]) {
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
