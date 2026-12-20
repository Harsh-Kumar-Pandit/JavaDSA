import java.util.Scanner;

public class Sum_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length");
        int l = sc.nextInt();
        int[] arr = new int[l];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element");
            int elm = sc.nextInt();
            arr[i] = elm;
            System.out.println(arr[i]);
        }
        int sum = 0;
        for (int i = 0; i < arr.length ; i++) {
          sum = sum + arr[i];
        }
        System.out.println(sum);

    }
}
