import java.util.Arrays;

public class MostFrequentOptimal {
    public static void main(String[] args) {
        String s = "ahusjsn";
        char x = getMostOccuredChar(s);
        System.out.println(x);
    }
    public static char getMostOccuredChar(String s){
        int n = s.length();
        int maxFreq = -1;
        char ans = s.charAt(0);
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        int i = 0;
        int j = 0;
        while(j<n){
            if(arr[i]==arr[j]) j++;
            else {
                int freq = j - i;
                if(freq > maxFreq){
                    maxFreq = freq;
                    ans = arr[i];
                }
                i = j;
            }
        }
        int freq = j - i;
        if(freq > maxFreq){
            maxFreq = freq;
            ans = arr[i];
        }
        return ans;
    }
}
