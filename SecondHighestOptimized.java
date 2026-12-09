public class SecondHighestOptimized {
    public static void main(String[] args) {

        int[] arr = {45000, 65000, 35000,
                     90000, 65000, 80000};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int salary : arr) {

            if (salary > highest) {
                secondHighest = highest;
                highest = salary;
            }
            else if (salary > secondHighest &&
                     salary != highest) {
                secondHighest = salary;
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("Second highest salary does not exist");
        } else {
            System.out.println(
                "Second Highest Salary: " + secondHighest
            );
        }
    }
}