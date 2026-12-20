import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(sc.hasNext()){
            if(sc.hasNextInt()){
                int x = sc.nextInt();
                int org = x;
                int  rev = 0;

                while (x > 0){
                    int a1 = x % 10;
                    rev = rev * 10 + a1;
                    x = x / 10;
                }

                if (org == rev)
                    System.out.println("Palindrome");
                else
                    System.out.println("Not Palindrome");

            } else {
                sc.next(); // skip invalid input
            }
        }
    }
}
