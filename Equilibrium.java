public class Equilibrium {
public static void main(String[] args) {
    int[] arr={1,2,3,4,5};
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
            System.out.println("equil ind:"+i);
            return;
        }
        ls+=arr[i];
    }System.out.println("no equilibrium index");}}