import java.util.ArrayList;
import java.util.Collections;

public class ArraylistBsic {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(25);
        arr.add(21);
        arr.add(23);
        arr.add(24);
        arr.add(26);
        arr.add(27);
        System.out.println(arr.get(3));
        arr.set(3, 50);
        System.out.println(arr);
        int n = arr.size();
        arr.add(78);//end me add
        arr.add(1, 100);//add at the middle
        System.out.println(arr);
        //size change;
        arr.remove(n-1);
        arr.remove(arr.size() - 1);
        Collections.reverse(arr);
        //reverse
        int i = 0;
        int j = arr.size() - 1;
        while (i<j) {
            int temp = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, temp);
            i++;
            j--;
        }
        ArrayList<Character> arr2 = new ArrayList<>();
    }
}
