import java.util.Scanner;
public class MaximumZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int sum=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            sum=Math.max(arr[i],arr[i]+sum);
            max=Math.max(sum,max);
        }System.out.println(max);}}
