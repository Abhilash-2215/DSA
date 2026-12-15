import java.util.Scanner;

public class MaxAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }

        int k=sc.nextInt();
        int max=Integer.MIN_VALUE;

        for(int i=0;i<=n-k;i++)
        {
            int sum=0;

            for(int j=i;j<i+k;j++)
            {
                sum=sum+arr[j];
            }

            if(sum>max)
            {
                max=sum;
            }
        }

        double avg=(double)max/k;
        System.out.println(avg);
    }
}