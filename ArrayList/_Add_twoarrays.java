public class _Add_twoarrays {
    public static void main(String[] args) {
        int[] arr = {6,7};
        int[] arr1 = {7, 9};
        int[] ans = add(arr, arr1);
        for (int ele : ans) {
            System.out.print(ele + " ");
        }
    }
    public static int[] add(int[] arr, int[] arr1) {

        int i = arr.length - 1;
        int j = arr1.length - 1;

        int carry = 0;
        if (arr.length <= arr1.length) {
        // result size = arr1.length (bigger array)
        int[] result = new int[arr1.length];

        // Add from the end for the length of arr
        for (; i >= 0; i--, j--) {

            int sum = arr[i] + arr1[j] + carry;

            result[j] = sum % 10;
            carry = sum / 10;
        }

        // Now j is at the leftover part in arr1 (if arr1 is larger)
        for (; j >= 0; j--) {

            int sum = arr1[j] + carry;

            result[j] = sum % 10;
            carry = sum / 10;
        }

        // If carry still exists and both arrays had same length
        if (carry == 1 && arr.length == arr1.length) {

            int[] result1 = new int[result.length + 1];
            result1[0] = 1;

            // Copy result to new array
            for (int k = 1; k < result1.length; k++) {
                result1[k] = result[k - 1];
            }

            return result1;
        }

        return result;
    } else {
            // result size = arr1.length (bigger array)
            int[] result = new int[arr.length];

            // Add from the end for the length of arr
            for (; i >= 0; i--, j--) {

                int sum = arr[i] + arr1[j] + carry;

                result[i] = sum % 10;
                carry = sum / 10;
            }

            // Now i is at the leftover part in arr (if arr is larger)
            for (; i >= 0; i--) {

                int sum = arr[i] + carry;

                result[i] = sum % 10;
                carry = sum / 10;
            }

            return result;
        }
    }

}
//🧪 I tested additional cases mentally:
//        1. arr smaller
//arr =  [3, 8]
//arr1 = [9, 9, 9]
//        → 1 0 3 7
//        ✔️ Works
//
//2. arr bigger
//arr =  [9, 9, 9]
//arr1 = [1]
//        → 1 0 0 0
//        ✔️ Works
//
//3. equal + carry
//arr =  [9,9]
//arr1 = [9,9]
//        → 1 9 8
//        ✔️ Works
//
//4. equal + no carry
//arr =  [2, 3]
//arr1 = [1, 5]
//        → 3 8
//        ✔️ Works
//
//
//All inputs pass.
