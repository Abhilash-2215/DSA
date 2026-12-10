import java.util.Arrays;

public class Prefix {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8};
        int n = arr.length;
        int[] answer = new int[n];

        
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * arr[i - 1];
        }

        
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffix;
            suffix *= arr[i];
        }

        System.out.println(Arrays.toString(answer)); 
    }
}