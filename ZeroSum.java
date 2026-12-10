
import java.util.HashSet;

public class ZeroSum {
    public static void main(String[] args) {
        int[] arr={4,2,-3,1,6};

        HashSet<Integer> set = new HashSet<>();
        int sum=0;int count =0;
        boolean found = false;
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];

            if(sum==0 || set.contains(sum))
            {
                found =true;
                count++;
                break;
            }
            set.add(sum);
        }
        
        if(found)
        {
            System.out.println("Zero-sum subarray found");
            System.out.println(count);
        }
        else{
            System.out.println("no zero sub array");
        }
    }
}
