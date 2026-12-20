import java.util.ArrayDeque;
import java.util.Deque;

class bracketPairs {
    void bracketsPairs(String s, int idx) {
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                st.push(i);
            }
            else if (s.charAt(i) == ')') {
                if (!st.isEmpty()) {
                    int openIdx = st.peek();

                    if (idx == openIdx) {
                        System.out.println(i);
                    }
                    if (idx == i) {
                        System.out.println(openIdx);
                    }

                    st.pop();
                }
            }
        }
    }
}
public class _4_bracketPairs {
    public static void main(String[] args) {


        bracketPairs st = new bracketPairs();
        String s = "(()())";
        st.bracketsPairs(s, 0);
    }
}

