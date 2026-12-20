public class ChangeString {
    public static void main(String[] args) {
        String s = "abGjhshbbJH";

        char z = s.charAt(0);
        if (Character.isLowerCase(z)) {
            System.out.println(s.toLowerCase());
        }
        else {
            System.out.println(s.toUpperCase());
        }
    }
}