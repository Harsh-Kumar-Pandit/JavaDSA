import javax.swing.plaf.synth.SynthLookAndFeel;
import java.util.Scanner;

public class SringBasics {
    public static void main(String[] args) {
        char[] arr = {'w', 'd', 'd'};
        for (char ele: arr) {
            System.out.print(ele + " ");
        }

        String x = "Disha";
        System.out.println(x);

        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(s);
        String t = sc.nextLine();
        System.out.println(t);
    }
}
