public class Reverse{
    static void reverse(int arr[],int start,int end)
    {
        while(start<end)
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;end--;
        }
    }
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int k=2;
        reverse(arr,0,arr.length-1);
        reverse(arr,0,1);
        reverse(arr,2,arr.length-1);

        for(int i : arr)
        {
            System.out.println(i);
        }
    }
}
