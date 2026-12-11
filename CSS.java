
public class CSS {
    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        int total = 0;

        int maxEnding = 0;
        int maxSum = Integer.MIN_VALUE;

        int minEnding = 0;
        int minSum = Integer.MAX_VALUE;

        for (int num : arr) {

            maxEnding = Math.max(num, maxEnding + num);
            maxSum = Math.max(maxSum, maxEnding);

            minEnding = Math.min(num, minEnding + num);
            minSum = Math.min(minSum, minEnding);

            total += num;
        }

        if (maxSum < 0) {
            System.out.println(maxSum);
        } else {

            int circularSum = total - minSum;

            System.out.println(Math.max(maxSum, circularSum));
        }
    }
}
