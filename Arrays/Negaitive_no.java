import java.util.Scanner;

public class Negaitive_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length");
        int l = sc.nextInt();
        int[] arr = new int[l];
        //Input
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element");
            int elm = sc.nextInt();
            arr[i] = elm;
            System.out.println(arr[i]);
        }
        //Output
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i] < 0) {
            System.out.println(arr[i]);
            }

        }
    }
}
