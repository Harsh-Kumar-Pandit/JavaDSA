import java.util.HashMap;

public class _3_Twosumhashmap {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int[] arr = target(nums, 9);
        System.out.print("{");
        for (int ele : arr) {
            System.out.print(ele + ",");
        }
        System.out.print("}");
    }
    public static int[] target(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length ; i++) {
            int num = nums[i];
            int complement = target - num;

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};//return index of that target no
            }
//            map.get(complement) --> index deta hai;
            map.put(num, i);
        }
        return new int[]{};//no solution
    }
}
