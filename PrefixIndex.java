import java.util.Arrays;

public class PrefixIndex {
public static void main(String[] args) {
    int[] arr={1,2,3,4,5};
    int[] arr1= new int[arr.length];
    arr1[0]=arr[0];int k=3;
    for(int i=1;i<=k;i++)
    {
        arr1[i]=arr1[i-1]+arr[i];
    }
    System.out.println(Arrays.toString(arr1));
}

    
}
