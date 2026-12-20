import java.util.ArrayDeque;
import java.util.Deque;

class NearesrSmallerValueIndex{
    public int[] smallerindex(int[] arr) {
        Deque<int[]> st = new ArrayDeque<>();
        int[] answer = new int[arr.length];

        for (int i = 0; i <= arr.length - 1; i++) {
            while (!st.isEmpty() && st.peek()[0] >= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                answer[i] = 0;
            }
            else {
                answer[i] = st.peek()[1];
            }
            st.push(new int[]{arr[i], i + 1});

        }
        return answer;
    }
}
public class _6_Nearest_Smaller_value {
    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 6, 2};
//        int[] arr = {1, 1, 2, 1};
        NearesrSmallerValueIndex s = new NearesrSmallerValueIndex();
        int[] ans = s.smallerindex(arr);
        for (int i = 0; i <= ans.length - 1; i++) {
            System.out.println(ans[i]);
        }
    }
}

