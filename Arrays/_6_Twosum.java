public class _6_Twosum {
    public static void main(String[] args) {
        int[] arr = {1, 5, 8, -3};
        System.out.println(twosum(arr,2));
    }
    public static boolean twosum(int[] arr, int target) {
        boolean sum = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) return true;
            }
        }
        return false;
    }
}
