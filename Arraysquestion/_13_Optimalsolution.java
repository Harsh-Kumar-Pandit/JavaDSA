public class _13_Optimalsolution {
    public static void main(String[] args) {
        int[] nums = {2, 3, -2, 0, 4};
        System.out.print(MaxProduct(nums));
    }
    public static int MaxProduct(int[] nums) {
        int prefix = 1;
        int suffix = 1;
        int Max = Integer.MIN_VALUE;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (prefix == 0) {
                prefix = 1;
            } if (suffix == 0) {
                suffix = 1;
            }
            prefix = prefix * nums[i];
            suffix = suffix * nums[n - i - 1];
            Max = Math.max(Max, Math.max(prefix, suffix));
        }
        return Max;
    }
}
