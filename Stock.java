
public class Stock {
    public static void main(String[] args) {

        int[] arr = {7, 2, 5, 1, 8, 3, 9};

        int min = Integer.MAX_VALUE;
        int profit = 0;
        int buy = 0;
        int sell = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
                buy = arr[i];
            }
            if(arr[i]-min>profit)
            {
                profit=arr[i]-min;
                sell=arr[i];
            }
        }
        System.out.println("Buy Price: " + buy);
        System.out.println("Sell Price: " + sell);
        System.out.println("Maximum Profit: " + profit);
    }
}
