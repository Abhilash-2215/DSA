public class DuplicateCheck {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 50};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    found = true;
                }
            }
        }

        if (found) {
            System.out.println("Duplicates found");
        } else {
            System.out.println("No duplicates");
        }
    }
}