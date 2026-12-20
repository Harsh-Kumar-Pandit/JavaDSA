public class _7_SecondMax {
    public static void main(String[] args) {
        int[] arr = {1,3, 2, 7, 5, 6};
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;

        //calculate max
        for (int i = 0; i < arr.length; i++) {
            if (max <= arr[i]) {
                max = arr[i];
            }
        }
        //calcuate secondmax
        for (int i = 0; i < arr.length; i++) {
            if (smax <= arr[i] && arr[i]!=max) {
                smax = arr[i];
            }
        }
        System.out.println("Max " + max);
        System.out.println("Smax " + smax);
    }
}
