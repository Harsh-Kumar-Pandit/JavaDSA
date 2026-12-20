import java.util.Collections;
import java.util.Vector;

public class _Add_one {
    public static void main(String[] args) {
//        int[] arr = {5, 6, 7, 8};
        int[] arr = {9, 9, 9};
        System.out.println(add_one(arr));
    }
    public static Vector<Integer> add_one(int[] arr) {
        Vector<Integer> ans = new Vector<>();
        int n = arr.length;
        int carry = 1;
        for (int i = arr.length - 1; i >= 0 ; i--) {
            if (arr[i] + carry <= 9) {
                ans.add(arr[i] + carry);
                carry = 0;
            } else {
                ans.add(0);
                carry = 1;
            }
        }
        if (carry == 1) ans.add(1);
        Collections.reverse(ans);
        return ans;
    }
}
