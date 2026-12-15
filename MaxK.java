public class MaxK {
    public static void main(String[] args) {
        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int k=3;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<=arr.length-k;i++)
        {
            int sum=0;

            for(int j=i;j<i+k;j++)
            {
                sum=sum+arr[j];
            }

            if(sum>max)
            {
                max=sum;
            }
        }
        System.out.println(max);
    }
}