import java.util.Scanner;

public class AllALphabetOccurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        // ASCII hash
        int[] hash = new int[256];

        // precompute
        for (char c : s.toCharArray()) {
            hash[c]++;
        }

        int q = sc.nextInt();

        while (q-- > 0) {
            char ch = sc.next().charAt(0);

            System.out.println(hash[ch]);
        }

        sc.close();
    }
}
