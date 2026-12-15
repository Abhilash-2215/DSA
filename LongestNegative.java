
import java.util.Scanner;

public class LongestNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();int max=0;
        int arr[] = new int[n];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();

        }
        
        for(int i=0;i<arr.length;i++)
        {
            int count=0;
            for(int j=i;j<arr.length;j++)
            {
                if(arr[j]<0)
                {
                    count++;
                }
                else{
                    break;
                }
            }if(count>max)
            {
                max=count;
            }
            
        }System.out.println(max);
    }
    
}
