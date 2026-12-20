import java.util.Spliterator;

public class _2_duplicatenumber {
    public static void main(String[] args) {
        int[] nums = {1, 3, 4, 2, 2};
        System.out.println(findDuplicate(nums));
    }
        public static int findDuplicate(int[] nums) {
            int i = 0;
            while (i < nums.length) {
                int correct = nums[i] - 1;
                if (nums[i] != nums[correct]) {
                    swap(nums, i, correct);
                } else {
                    i++;
                }
            }
            for (int j = 0; j < nums.length; j++) {
                if (nums[j] != j + 1) {
                    return nums[j];
                }
            }
            return -1; // Changed from 0 to -1 for clarity (0 is a valid value in some cases)
        }

        static void swap(int[] nums, int first, int second) {
            int temp = nums[first];
            nums[first] = nums[second];
            nums[second] = temp;
        }

}


//public static int findDuplicate(int[] nums) {
//    for (int i = 0; i < nums.length; i++) {
//        for (int j = i + 1; j < nums.length; j++) {
//            if (nums[i] == nums[j]) {
//                return nums[i];
//            }
//        }
//    }
//    return -1;
//}
