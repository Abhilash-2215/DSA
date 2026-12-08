import java.util.Scanner;

public class PalindromeOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;

        int div = 1;

        while (temp / div >= 10) {
            div *= 10;
        }

        boolean palindrome = true;

        while (temp > 0) {
            int first = temp / div;
            int last = temp % 10;

            if (first != last) {
                palindrome = false;
                break;
            }

            temp = (temp % div) / 10;
            div /= 100;
        }

        if (palindrome)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}