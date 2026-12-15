public class MinK {
    public static void main(String[] args) {
        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int k=3;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<=arr.length-k;i++)
        {
            int sum=0;

            for(int j=i;j<i+k;j++)
            {
                sum=sum+arr[j];
            }

            if(sum<min)
            {
                min=sum;
            }
        }
        System.out.println(min);
    }
}