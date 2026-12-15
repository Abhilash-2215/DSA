import java.util.Scanner;

public class MaxProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }

        long max=arr[0];
        long min=arr[0];
        long ans=arr[0];

        for(int i=1;i<arr.length;i++)
        {
            long a=arr[i];

            long x=max*a;
            long y=min*a;

            max=Math.max(a,Math.max(x,y));
            min=Math.min(a,Math.min(x,y));

            ans=Math.max(ans,max);
        }

        System.out.println(ans);
    }
}