import java.util.HashMap;

public class MaxOccurance {
    public static void main(String args[])
    {
        int arr[]={4,2,4,3,2,4,2};
        HashMap<Integer,Integer> a = new HashMap<>();

        for(int x :arr)
        {
            a.put(x,a.getOrDefault(x,0)+1);
        }
        int max=0;int ans=0;
        for(int x:arr)
        {
            if(a.get(x)>max)
            {
                max=a.get(x);
                ans = x;
            }
            else if(a.get(x)==max && x< ans)
            {
                ans=x;
            }
        }System.out.println(ans);
    }
}
