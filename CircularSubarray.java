public class CircularSubarray {
    public static void main(String[] args) {

        int arr[] = {1,2,3};

        int max = arr[0];
        int min = arr[0];

        int sum = 0;
        int maxSum = 0;
        int minSum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            maxSum = Math.max(arr[i], maxSum + arr[i]);
            max = Math.max(max, maxSum);

            minSum = Math.min(arr[i], minSum + arr[i]);
            min = Math.min(min, minSum);
        }

        if (max < 0) {
            System.out.println(max);
        } else {
            System.out.println(Math.max(max, sum - min));
        }
    }
}