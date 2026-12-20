import java.util.ArrayList;

public class StringBuilders {
    public static void main(String[] args) {
        String s = "hello";

        StringBuilder sb = new StringBuilder(s);
//        sb.reverse();

        int i = 0; int j = sb.length() - 1;

        while (i < j) {
            char temp1 = sb.charAt(i);
            char temp2 = sb.charAt(j);
            sb.setCharAt(i, temp2);
            sb.setCharAt(j, temp1);
            i++;
            j--;
        }
        System.out.println(sb.toString());
    }
}


//StringBuilder is a mutable sequence of characters.
//Unlike String, which is immutable (cannot change after creation),
//StringBuilder lets you modify the same object.