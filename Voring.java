public class Voring {
    public static void main(String[] args) {
        int arr[]={2,2,1,2,3,2,2};
        int count=0;
        int cand=0;
        for(int i=0;i<arr.length;i++)
        {
            if(count==0)
            {
                cand=arr[i];
            }
            if(arr[i]==cand)
            {
                count++;
            }else{
                count--;
            }
        }
        if(count>arr.length/2)
        {
            System.out.println("Majority found:"+cand);
        }else{
            System.out.println("no majority fouhd");
        }
    }
    
}
