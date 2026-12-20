public class Pattern28 {
    public static void main(String[] args) {
        Pattern(4);
    }
    static void Pattern(int n) {
        for (int row = 0; row <= 2 * n  ; row++) {
            int totalColInRow = row > n ? 2 * n - row: row;
            int noOfSpaces = n - totalColInRow;
            for (int s = 0; s < noOfSpaces; s++) {
                System.out.print(" ");
            }
            for (int col = 0; col <= totalColInRow ; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
