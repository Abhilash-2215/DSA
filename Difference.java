public class Difference {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int total=0;
        int mindiff=Integer.MAX_VALUE;
        for (int i =0; i < arr.length; i++) {
            total+=arr[i];
        }
        int ls=0;
        for(int i=0;i<arr.length;i++)
        {
            int rs=total-ls-arr[i];
            int d=Math.abs(ls-rs);
            
            if(d<mindiff)
            {
                mindiff=d;
            
            }
            ls+=arr[i];

        }System.out.println("mindiff:"+mindiff);
    }
    
}
