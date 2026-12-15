import java.util.Scanner;

public class EverySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        for(int i=0; i<arr.length; i++)
        {
            for(int j=i; j<arr.length; j++)
            {
                int sum = 0;

                for(int k=i; k<=j; k++)
                {
                    sum += arr[k];
                    System.out.print(arr[k] + " ");
                }

                System.out.println(" Sum: " + sum);
            }
        }
    }
}