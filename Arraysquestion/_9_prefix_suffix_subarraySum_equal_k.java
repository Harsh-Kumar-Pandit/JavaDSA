public class _9_prefix_suffix_subarraySum_equal_k {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1};
        System.out.println(subarraySum(nums, 2));
    }
    //much time O(n2)
    public static int subarraySum(int[] nums, int k) {
        int ans = Integer.MIN_VALUE;
        int count = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int prefix = 0;
            for (int j = i; j < n; j++) {
                prefix = nums[j] + prefix;
                if (prefix == k) {
                    count++;
                }
            }
        }
        return count;
    }
}
