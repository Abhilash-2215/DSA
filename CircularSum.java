public class CircularSum {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4,5};
        int total=0;
        for(int i =0;i<arr.length;i++)
        {
            total+=arr[i];
        }
        int crs=arr[0]+arr[arr.length-1];
        System.out.println(crs);
    }
    
}
