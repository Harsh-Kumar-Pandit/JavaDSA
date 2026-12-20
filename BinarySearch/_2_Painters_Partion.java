public class _2_Painters_Partion {
    public static void main(String[] args) {
        int[] boards = {10, 20, 30, 40};
        System.out.println(paintersPartition(boards, 2));
    }

    public static boolean canpaint(int[] boards, int maxWork, int k) {
        int painters = 1;
        int sum = 0;

        for (int board : boards) {
            if (sum + board <= maxWork) {
                sum+=board;
            }
            else {
                painters++;
                sum = board;
            }
            if (painters > k){
                return false;
            }
        }
        return true;
    }
    public static int paintersPartition(int[] boards, int k) {
        int low = 0;
        int high = 0;
        for (int board: boards) {
            low = Math.max(low, board);
            high+=board;
        }

        while(low<high) {
            int mid = low + (high - low) / 2;

            if (canpaint(boards, mid, k)){
                high = mid;
            }
            else {
                low = mid + 1;
            }
        }
        return low;
    }
}
