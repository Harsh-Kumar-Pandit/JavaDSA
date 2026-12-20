public class _6_Merge_2_sorted_array {
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4, 0, 0, 0, 0};
        int[] nums2 = {2, 3, 6, 7};
        int m = 4;
        int n = 4;
        merger2arrays(nums1, m, nums2, n);
        for (int ele : nums1) {
            System.out.print(ele + " ");
        }
    }
    public static void merger2arrays(int[] nums1, int m, int[] nums2, int n) {
        int a = m - 1;
        int b = n - 1;
        int c = m + n - 1;

        while (b >= 0) {
            if (a >= 0 && nums1[a] > nums2[b]) {
                nums1[c] = nums1[a];
                a--;
            } else {
                nums1[c] = nums2[b];
                b--;
            }
            c--;
        }
    }
}
