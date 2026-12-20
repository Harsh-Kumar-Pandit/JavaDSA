import java.util.Arrays;

public class _3_ShallowCopyDeepCOPY {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        int[] x = arr;//x is shallow copy of arr
        x[0] = 60;
        System.out.println(arr[0]);
        //deep copy
        int[] y = Arrays.copyOf(arr, arr.length);
        y[0] = 100;
        System.out.println(arr[0]);
        System.out.println(y[0]);
    }
}
