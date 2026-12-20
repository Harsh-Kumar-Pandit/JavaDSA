public class Pattern3 {
    public static void main(String[] args) {
        Pattren(4);
    }
    static void Pattren(int n) {
        for (int row = 1; row <= n ; row++) {
            for (int col = 1; col <= n-row+1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
