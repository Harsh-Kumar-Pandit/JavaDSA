import java.util.Scanner;

public class Ocurrance_Alphabet {
    public static void main(String[] args) {
        String s;
        Scanner sc = new Scanner(System.in);
        s = sc.next();
        //If lowercase exists only
        int[] hash = new int[26];
        for (int i = 0; i < s.length(); i++){
            hash[s.charAt(i) - 'a']++;
        }

        int q = sc.nextInt();


        while (q-- > 0){
            char x = sc.next().charAt(0);
            System.out.println(hash[x-'a']);
        }

    }
}
