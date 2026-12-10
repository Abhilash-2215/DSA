public class Pivot {
    public static void main(String[] args) {
        int[] arr={1, 7, 3, 6, 5, 6};
        int total=0;
        for(int i=0;i<arr.length;i++)
        {
            total+=arr[i];
        }
        int ls=0;
        for(int i=0;i<arr.length;i++)
        {
            int rs=total-ls-arr[i];
             if(ls==rs)
        {
            System.out.println("founf at:"+i);
        }
        ls+=arr[i];    
    }

       
    }
    
}
