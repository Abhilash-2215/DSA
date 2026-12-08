import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }

        boolean allPositive = true;

        for(int i=0;i<n;i++) {
            if(arr[i] <= 0) {
                allPositive = false;
                break;
            }
        }

        if(allPositive)
            System.out.println("All Positive");
        else
            System.out.println("Not All Positive");
    }
}