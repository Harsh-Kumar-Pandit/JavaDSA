public class _13_Maximum_product_subarray {
    public static void main(String[] args) {
    }
    //all test cases pass nahi hota
    public static int maxProduct(int[] nums) {
        int n = nums.length;
        int prefix = 1;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            prefix = prefix * nums[i];
            max = Math.max(max, prefix);
            if (prefix == 0) {
                prefix = 1;
            }
        }
        return max;
    }
}
