import java.util.HashSet;

public class TwoSum {
    public static void main(String[] args) {

        int[] arr = {10, 20, 35, 40, 50, 60};
        int target = 90;

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {

            int need = target - num;

            if (set.contains(need)) {
                System.out.println(need + " + " + num + " = " + target);
                break;
            }

            set.add(num);
        }
    }
}