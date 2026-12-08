import java.util.Scanner;

public class LargestDigitBrute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;
        int count = 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        int arr[] = new int[count];

        temp = n;

        for (int i = 0; i < count; i++) {
            arr[i] = temp % 10;
            temp /= 10;
        }

        int max = arr[0];

        for (int i = 1; i < count; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println(max);
    }
}