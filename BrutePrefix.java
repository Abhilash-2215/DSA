public class BrutePrefix {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int result[]=new int[arr.length];

        for(int i =0;i<arr.length;i++)
        {
            int prod=1;
            for(int j=0;j<arr.length;j++)
            {
                if(i!=j)
                {
                    prod*=arr[j];
                }
            }
            result[i]=prod;
        }
    }
    
}
