import java.util.Arrays;

public class _8_2sum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3,5, 7 , 9};
        int target = 9;
        //if T.C. is given o(n) then it can run in o(nlogn) in general
        //change the same error
        Arrays.sort(arr);//T.C. nLOGn, S.C. n
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        int n = arr.length;
        int j = n - 1;


        boolean found = false;
        int m = 0;
        int i = 0;
        for (; i < n; ) {
            if (arr[i] + arr[j] > target) {
                j--;
            }else if (arr[i] + arr[j] == target){
                found = true;
                break;
            }else {
                i++;
            }
            m = i;
        }
        System.out.print(found + " " + m + " " + j);
        //Not good use while loop and this method is not good for finding indises if arr sort method is used
    }
}
