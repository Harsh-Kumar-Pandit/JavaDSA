import java.util.ArrayList;
import java.util.Arrays;

public class _9_commonEle {
    public static void main(String[] args) {
        int[] a = {2, 3, 2, 1, 4, 5, 4,3 ,2};
        int[] b = {2,2, 3, 4};
        ArrayList<Integer> c = commonElement(a, b);
        for (int ele : c) {
            System.out.print(ele + " ");
        }
    }
    public static ArrayList<Integer> commonElement(int[] a, int[] b) {
        ArrayList<Integer> c = new ArrayList<>();
        Arrays.sort(a);
        Arrays.sort(b);
        int i = 0;
        int j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) {
                c.add(a[i]);
                i++;
                j++;
            } else if (a[i] > b[j]) {
                j++;
            } else if (a[i] < b[j]) {
                i++;
            }
        }
        return c;
    }
}


//public int[] intersect(int[] nums1, int[] nums2) {
//    Arrays.sort(nums1);
//    Arrays.sort(nums2);
//
//    ArrayList<Integer> list = new ArrayList<>();
//
//    int i = 0, j = 0;
//
//    while (i < nums1.length && j < nums2.length) {
//        if (nums1[i] == nums2[j]) {
//            list.add(nums1[i]);
//            i++;
//            j++;
//        } else if (nums1[i] < nums2[j]) {
//            i++;
//        } else {
//            j++;
//        }
//    }

    // Convert ArrayList to array if int[] is given
//    int[] result = new int[list.size()];
//    for (int k = 0; k < list.size(); k++) {
//        result[k] = list.get(k);
//    }
//
//    return result;

