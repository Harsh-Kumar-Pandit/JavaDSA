
import java.util.Scanner;

public class number1_n {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println("=== RECURSION ===");

        System.out.println("1 to N:");
        print1ToN(1, n);

        System.out.println("\nN to 1:");
        printNTo1(n);

        System.out.println("\n=== BACKTRACKING ===");

        System.out.println("1 to N:");
        print1ToN_Backtrack(n);

        System.out.println("\nN to 1:");
        printNTo1_Backtrack(1, n);
    }

    /*
     * =====================================================
     * RECURSION: Print 1 to N
     * =====================================================
     *
     * Rule:
     * Print BEFORE recursive call
     *
     * Call Flow:
     * 1 -> 2 -> 3 -> 4 -> 5
     *
     * Output:
     * 1 2 3 4 5
     */
    public static void print1ToN(int i, int n) {
        if (i > n)
            return;

        System.out.println(i);

        print1ToN(i + 1, n);
    }

    /*
     * =====================================================
     * RECURSION: Print N to 1
     * =====================================================
     *
     * Rule:
     * Print BEFORE recursive call
     *
     * Call Flow:
     * 5 -> 4 -> 3 -> 2 -> 1
     *
     * Output:
     * 5 4 3 2 1
     */
    public static void printNTo1(int i) {
        if (i < 1)
            return;

        System.out.println(i);

        printNTo1(i - 1);
    }

    /*
     * =====================================================
     * BACKTRACKING: Print 1 to N
     * =====================================================
     *
     * Rule:
     * Recursive call FIRST
     * Print while RETURNING
     *
     * Calls:
     * 5 -> 4 -> 3 -> 2 -> 1 -> 0
     *
     * Returns:
     * 1 <- 2 <- 3 <- 4 <- 5
     *
     * Output:
     * 1 2 3 4 5
     */
    public static void print1ToN_Backtrack(int i) {
        if (i < 1)
            return;

        print1ToN_Backtrack(i - 1);

        System.out.println(i);
    }

    /*
     * =====================================================
     * BACKTRACKING: Print N to 1
     * =====================================================
     *
     * Rule:
     * Recursive call FIRST
     * Print while RETURNING
     *
     * Calls:
     * 1 -> 2 -> 3 -> 4 -> 5 -> 6
     *
     * Returns:
     * 5 <- 4 <- 3 <- 2 <- 1
     *
     * Output:
     * 5 4 3 2 1
     */
    public static void printNTo1_Backtrack(int i, int n) {
        if (i > n)
            return;

        printNTo1_Backtrack(i + 1, n);

        System.out.println(i);
    }
}

/*
=====================================================
MEMORY TRICK
=====================================================

Print BEFORE recursion
=> Output follows CALL direction

Print AFTER recursion
=> Output follows RETURN direction

-----------------------------------------------------

Recursion:
Work ↓
Recursive Call ↓

Backtracking:
Recursive Call ↓
Work ↑

-----------------------------------------------------

Time Complexity: O(n)
Space Complexity: O(n)

Reason:
n recursive calls are stored in stack.
*/