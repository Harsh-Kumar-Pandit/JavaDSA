import java.util.HashMap;

public class ApeealString {
    public static void main(String[] args) {
        String s = "abbca";
        int n = s.length();

        HashMap<Character, Integer> lastSeen = new HashMap<>();
        int count = 0;
        for (int i = 0; i < s.length; i++) {
            int count += s.length() * (i + 1) * (s.length() - i);
        }
    }
}
