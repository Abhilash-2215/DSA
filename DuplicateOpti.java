
import java.util.HashSet;

public class DuplicateOpti {
    public static void main(String[] args) {
        int[] arr={101,205,301,205,405,101,501};

        HashSet<Integer> a= new HashSet<>();
        HashSet<Integer> b = new HashSet<>();
        for(int id : arr)
        {
            if(!a.add(id))
            {
                b.add(id);
            }
        }System.out.println("duplicates are:"+b);
    }
    
}
