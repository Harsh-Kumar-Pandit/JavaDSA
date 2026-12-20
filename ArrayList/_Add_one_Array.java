public class _Add_one_Array {
    public static void main(String[] args) {
//        int[] digits = {9, 9, 9};
        int[] digits = {1, 2, 3, 4};
        int[] arr = plusOne(digits);
        for (int i = 0; i < arr.length ; i++) {
            System.out.print(arr[i] + " ");
        }
    }
        public static int[] plusOne(int[] digits) {
            int carry = 1;
            for(int i = digits.length - 1; i >= 0; i--) {
                if(digits[i] + carry <= 9) {
                    digits[i] = digits[i] + carry;
                    carry = 0;
                    break;
                } else {
                    digits[i] = 0;
                    carry = 1;
                }
            }
            if(carry == 1) {
                int[] ans = new int[digits.length + 1];
                // for(int i = 0; i < ans.length; i++) {
                //     if (i == 0) ans[i] = 1;
                //     else ans[i] = 0;

                // }
                ans[0] = 1;
                return ans;
            }else return digits;

        }
}
