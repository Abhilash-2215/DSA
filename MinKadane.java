import java.util.Scanner;

public class MinKadane {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        int min=arr[0];int sum=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            sum=Math.min(arr[i],sum+arr[i]);
            min=Math.min(sum,min);
        }
        System.out.println(min);
    }
    
}
