
import java.util.*;

public class Rank {
    public static void main(String[] args) {
        int[] arr={40,10,20,30};
        int[] clone=arr.clone();
        Arrays.sort(clone);
        HashMap<Integer,Integer> h= new HashMap<>();
        int rank=1;
        for(int i=0;i<clone.length;i++)
        {
            if(!h.containsKey(clone[i]))
            {
                h.put(clone[i], rank);
                rank++;
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=h.get(arr[i]);
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
