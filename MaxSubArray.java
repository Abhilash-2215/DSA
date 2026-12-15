import java.util.Scanner;

public class MaxSubArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]+=sc.nextInt();
        }
        int max=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            int sum=0;
            for(int j=i;j<arr.length;j++)
            {
                sum+=arr[j];

                if(sum>max)
                {
                    max=sum;
                }
            }
        }System.out.println(max);

    }
}