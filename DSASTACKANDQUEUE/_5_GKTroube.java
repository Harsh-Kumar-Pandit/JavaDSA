
import java.util.*;

public class _5_GKTroube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int k = Integer.parseInt(sc.nextLine().trim());

        Deque<int[]> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (!stack.isEmpty() && stack.peek()[0] == c) {
                stack.peek()[1]++;
            } else {
                stack.push(new int[]{c, 1});
            }

            if (stack.peek()[1] == k) {
                stack.pop();
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!stack.isEmpty()) {
            int[] top = stack.removeLast();

            for (int i = 0; i < top[1]; i++) {
                ans.append((char) top[0]);
            }
        }

        System.out.println(ans);
        sc.close();
    }
}
