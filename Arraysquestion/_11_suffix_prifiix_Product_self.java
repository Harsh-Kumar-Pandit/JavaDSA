public class _11_suffix_prifiix_Product_self {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        int[] ans = Product_self(nums);
        for (int ele: ans) {
            System.out.print(ele + " ");
        }
    }
    public static int[] Product_self(int[] nums) {
        int n = nums.length - 1;
        int[] arr = new int[nums.length];
        for (int i = 0; i <= n; i++) {
            int mul = 1;
            for (int j = 0; j <= n; j++) {
                if (i == j) {
                    continue;
                } else {
                    mul = mul * nums[j] ;
                }

            }
            arr[i] = mul;
        }
        return arr;
    }
}
