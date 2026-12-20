public class Fibo {
    public static void main(String[] args) {
        for (int i = 90; i < 94; i++) {
            System.out.println(fiboFormula(i));
        }
    }

    static long fiboFormula(int n) {
        return (long) (Math.pow(((1 + Math.sqrt(5)) / 2), n) / Math.sqrt(5));
//        return Math.round(Math.pow((1 + Math.sqrt(5)) / 2, n) / Math.sqrt(5));

        //maximum of answer would be 2147483647 because int if long then more no
    }
}
