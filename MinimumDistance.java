public class MinimumDistance {
    public static void main(String[] args) {
        int arr[] = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};
        int x = 5;
        int y = 6;
        int lastx = -1;
        int lasty = -1;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                lastx = i;
            } else if (arr[i] == y) {
                lasty = i;
            }

            if (lastx != -1 && lasty != -1) {
                min = Math.abs(lastx-lasty);
            }
        }

        System.out.println(min);
    }
}
