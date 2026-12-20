import java.util.Scanner;

public class Max_Min {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 15, 2, 13};
        //Output Max
//        int max = arr[0];
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            else{
                continue;
            }

        }
        System.out.println(max);
        //Output Min
//        int min = arr[0];
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            else{
                continue;
            }

        }
        System.out.println(min);
    }
}
