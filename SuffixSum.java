import java.util.Arrays;

public class SuffixSum {
public static void main(String[] args) {
    int[] arr={1,2,3,4,5};
    int[] arr1= new int[arr.length];
    arr1[arr.length-1]=arr[arr.length-1];
    for(int i=arr.length-2;i>=0;i--)
    {
        arr1[i]=arr1[i+1]+arr[i];
    }
    System.out.println(Arrays.toString(arr1));
}

    
}
