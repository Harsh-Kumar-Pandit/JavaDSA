public class Pattern5 {
    public static void main(String[] args) {
        Pattern(4);
    }
    static void Pattern(int n) {
        for (int row = 0; row <= 2 * n  ; row++) {
            int totalColInRow = row > n ? 2 * n - row: row;
            for (int col = 0; col <= totalColInRow ; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
