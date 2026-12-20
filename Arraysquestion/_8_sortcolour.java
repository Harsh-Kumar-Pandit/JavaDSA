public class _8_sortcolour {
    public static void main(String[] args) {
        int[] nums = {2,0,2,1,1,0};

        sortColors(nums);
        for (int ele: nums) {
            System.out.print(ele + " ");
        }
    }

    public static void sortColors(int[] nums) {
        int i = 0;
        int j = 0;
        int k = nums.length - 1;

        while (j <= k) {
            if (nums[j] == 2) {
                swap(nums, j, k);
                k--;
            } else if (nums[j] == 0) {
                swap(nums, j, i);
                j++;
                i++;
            } else {
                j++;
            }
        }
    }
    public static void swap(int[] nums,int a, int b) {
        int temp = nums[b];
        nums[b] = nums[a];
        nums[a] = temp;
    }

}
