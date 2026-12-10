public class Count {
    public static void main(String[] args) {
        int positive=0,negative=0,zero=0;
        int[] arr={1,2,3,4-5,-6,0};
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>0){positive++;}
            else if(arr[i]<0){negative++;}
            else{zero++;}
        }
        System.out.println("zero:" + zero + " positive:" + positive + " negative:" + negative);
    }
    
}
