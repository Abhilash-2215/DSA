public class Split {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4, 5, 60};

        int total = 0;

        for (int i = 0; i < a.length; i++) {
            total = total + a[i];
        }

        int leftSum = 0;
        boolean found = false;

        for (int i = 0; i < a.length; i++) {

            leftSum = leftSum + a[i];

            int rightSum = total - leftSum;

            if (leftSum == rightSum) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Can be divided into two equal sum parts");
        } else {
            System.out.println("Cannot be divided into two equal sum parts");
        }
    }
}
