public class _10_suffix_preffix_maxSubarray_KadanesAlgo {
    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(maxSubarray(nums));
    }
    public static int maxSubarray(int[] nums) {
        //Kadanes Algorithm
        int Suffix = 0;
        int Max = Integer.MIN_VALUE;
        for (int i = nums.length - 1; i >= 0; i--) {
            Suffix = Suffix + nums[i];
            Max = Math.max(Suffix, Max);
            if (Suffix < 0) {
                Suffix = 0;
            }
        }
        return Max;
    }
}
