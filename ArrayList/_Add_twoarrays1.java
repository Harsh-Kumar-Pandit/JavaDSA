public class _Add_twoarrays1 {

    public static void main(String[] args) {
        int[] arr = {6,7};
        int[] arr1 = {7,9};
        int[] ans = add(arr, arr1);
        for (int x : ans) System.out.print(x + " ");
    }

    public static int[] add(int[] arr, int[] arr1) {

        int i = arr.length - 1;
        int j = arr1.length - 1;
        int k = Math.max(arr.length, arr1.length);

        int[] result = new int[k];
        int carry = 0;

        // Add from the end until both arrays finish
        while (i >= 0 || j >= 0) {

            int x = (i >= 0 ? arr[i] : 0);
            int y = (j >= 0 ? arr1[j] : 0);

            int sum = x + y + carry;

            result[--k] = sum % 10;
            carry = sum / 10;

            i--;
            j--;
        }

        // If carry is left, expand the array
        if (carry > 0) {
            int[] ans = new int[result.length + 1];
            ans[0] = carry;
            System.arraycopy(result, 0, ans, 1, result.length);
            return ans;
        }

        return result;
    }
}
