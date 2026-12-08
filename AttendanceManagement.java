import java.util.LinkedList;
import java.util.Scanner;

public class AttendanceManagement {
    public static void main(String[] args) {
        LinkedList<Integer> employees = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Check In");
            System.out.println("2.Check Out");
            System.out.println("3.Display Employees");
            System.out.println("4.Search Employee");
            System.out.println("5.Total Employees Present");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    employees.add(id);
                    System.out.println("Employee Checked In");
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();
                    if (employees.remove(Integer.valueOf(id))) {
                        System.out.println("Employee Checked Out");
                    } else {
                        System.out.println("Employee Not Found");
                    }
                    break;

                case 3:
                    System.out.println("Available Employees: " + employees);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();
                    if (employees.contains(id)) {
                        System.out.println("Employee Present");
                    } else {
                        System.out.println("Employee Not Present");
                    }
                    break;

                case 5:
                    System.out.println("Total Employees Present: " + employees.size());
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}