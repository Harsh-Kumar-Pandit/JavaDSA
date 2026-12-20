public class _11_Segregate0sand1s {
    public static void main(String[] args) {
        int[] arr = {0,1,0,1,1, 0, 0, 1, 0};
        segregate0and1(arr);
    }
    public static void segregate0and1(int[] arr) {
        int no_zeros = 0;
        //two pass solution;
        for (int ele : arr) {
            if(ele == 0) no_zeros++;
        }
        for (int i = 0; i < no_zeros ; i++) {
            arr[i] = 0;
        }
        for (int i = no_zeros; i < arr.length ; i++) {
            arr[i] = 1;
        }
        for (int i = 0; i < arr.length ; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
