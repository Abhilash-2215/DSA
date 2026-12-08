import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String dept;
    int marks;

    Student(int id, String name, String dept, int marks) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " + dept + " " + marks);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Search 4.Update Marks 5.Delete 6.Above 80 7.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    list.add(new Student(id, name, dept, marks));
                    System.out.println("Student Added");
                    break;

                case 2:
                    for (Student s : list) {
                        s.display();
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    boolean found = false;

                    for (Student s : list) {
                        if (s.id == sid) {
                            s.display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    sid = sc.nextInt();

                    for (Student s : list) {
                        if (s.id == sid) {
                            System.out.print("Enter New Marks: ");
                            s.marks = sc.nextInt();
                            System.out.println("Marks Updated");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    sid = sc.nextInt();

                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).id == sid) {
                            list.remove(i);
                            System.out.println("Student Deleted");
                            break;
                        }
                    }
                    break;

                case 6:
                    System.out.println("Students Scored Above 80:");
                    for (Student s : list) {
                        if (s.marks > 80) {
                            s.display();
                        }
                    }
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}