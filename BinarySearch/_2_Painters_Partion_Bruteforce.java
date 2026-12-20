public class _2_Painters_Partion_Bruteforce {
    public static void main(String[] args) {
        int[] boards = {26, 28, 15, 27};
        System.out.println(paintersPatition(boards));
    }

    public static int paintersPatition(int[] boards) {
        int n = boards.length;
        int result = Integer.MAX_VALUE;

        for (int i = 0; i < n - 1; i++) {
            int sum1 = 0;
            int sum2 = 0;

            for (int j = 0; j <= i; j++) {
                sum1+=boards[j];            }

            for (int j = i + 1; j < n ; j++) {
                sum2+=boards[j];
            }
            int maxWork = Math.max(sum1, sum2);

            result = Math.min(result, maxWork);
        }
        return result;
    }
}
