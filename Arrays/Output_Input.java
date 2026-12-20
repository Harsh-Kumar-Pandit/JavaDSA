import java.util.Scanner;

public class Output_Input {
    public static void main(String[] args) {
        int[] arr = {5, 4, 6, 7, 1};
        //Output
        for (int i = 0; i < arr.length ; i++) {
            System.out.println(arr[i]);
        }
        //Input
        int[] arr1 = new int[7];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr1.length ; i++) {
            System.out.println("enter the element");
            int x = sc.nextInt();
            arr1[i] = x;
        }
        //Output
        for (int i = 0; i < arr1.length ; i++) {
            System.out.println(arr1[i]);
        }
        //Output * 2
        for (int i = 0; i < arr1.length ; i++) {
            System.out.println(arr1[i] * 2);
        }//Arrays does not change here
    }
}
