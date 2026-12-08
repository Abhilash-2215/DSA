import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentMarksManagement {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student Marks");
            System.out.println("2. Update Marks");
            System.out.println("3. Search Marks");
            System.out.println("4. Highest Marks");
            System.out.println("5. Average Marks");
            System.out.println("6. Passed Students");
            System.out.println("7. Display All");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter marks: ");
                    int marks = sc.nextInt();
                    students.put(name, marks);
                    System.out.println("Student Added");
                    break;

                case 2:
                    System.out.print("Enter student name: ");
                    name = sc.nextLine();
                    if (students.containsKey(name)) {
                        System.out.print("Enter new marks: ");
                        marks = sc.nextInt();
                        students.put(name, marks);
                        System.out.println("Marks Updated");
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter student name: ");
                    name = sc.nextLine();
                    if (students.containsKey(name)) {
                        System.out.println("Marks = " + students.get(name));
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    String topStudent = "";
                    int maxMarks = -1;

                    for (Map.Entry<String, Integer> entry : students.entrySet()) {
                        if (entry.getValue() > maxMarks) {
                            maxMarks = entry.getValue();
                            topStudent = entry.getKey();
                        }
                    }

                    System.out.println("Highest Marks Student: " + topStudent);
                    System.out.println("Marks: " + maxMarks);
                    break;

                case 5:
                    int total = 0;

                    for (int m : students.values()) {
                        total += m;
                    }

                    if (students.size() > 0) {
                        double avg = (double) total / students.size();
                        System.out.println("Average Marks: " + avg);
                    } else {
                        System.out.println("No Students");
                    }
                    break;

                case 6:
                    System.out.println("Passed Students:");
                    for (Map.Entry<String, Integer> entry : students.entrySet()) {
                        if (entry.getValue() >= 35) {
                            System.out.println(entry.getKey() + " - " + entry.getValue());
                        }
                    }
                    break;

                case 7:
                    System.out.println(students);
                    break;

                case 8:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}