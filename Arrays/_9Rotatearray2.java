public class _9Rotatearray2 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        rotate(nums, 3);
    }
        public static void rotate(int[] nums, int k) {
            for (int i = 0; i < (nums.length - k)/2; i++) {
                int temp = nums[i];
                nums[i] = nums[nums.length - k - 1 - i];
                nums[nums.length - k - 1 - i] = temp;
            }
            for (int i = nums.length - k; i < (nums.length - k + nums.length - 1) / 2 + 1; i++) {
                int mirror = nums.length - k + nums.length - 1 - i;

                int temp = nums[i];
                nums[i] = nums[mirror];
                nums[mirror] = temp;
            }

            for (int i = 0; i < nums.length/2; i++) {
                int temp = nums[i];
                nums[i] = nums[nums.length - i - 1];
                nums[nums.length - i - 1] = temp;
            }
        }

}
