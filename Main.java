
public class Main {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4, 5};

        int total = 0;

        for (int i = 0; i < a.length; i++) {
            total = total + a[i];
        }

        int leftSum = 0;

        for (int i = 0; i < a.length; i++) {

            int rightSum = total - leftSum - a[i];

            System.out.println("Index " + i +
                    ": Left = " + leftSum +
                    ", Right = " + rightSum);

            leftSum = leftSum + a[i];
        }
    }
}
