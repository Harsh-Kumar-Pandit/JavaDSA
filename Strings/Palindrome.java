import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        boolean isPalindrome = true;

        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
            else {
                isPalindrome = true;
            }
        }

        if (isPalindrome) {
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not a Palindorme");
        }
    }
}
