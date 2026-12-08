import java.util.HashMap;
import java.util.Scanner;

public class ContactDirectory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> contacts = new HashMap<>();

        while (true) {
            System.out.println("\n1.Add Contact");
            System.out.println("2.Search Contact");
            System.out.println("3.Update Contact");
            System.out.println("4.Delete Contact");
            System.out.println("5.Display All Contacts");
            System.out.println("6.Check Contact Exists");
            System.out.println("7.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Mobile Number: ");
                    String number = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.println("Contact already exists.");
                    } else {
                        contacts.put(name, number);
                        System.out.println("Contact added.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.println("Mobile Number: " + contacts.get(name));
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.print("Enter New Mobile Number: ");
                        number = sc.nextLine();
                        contacts.put(name, number);
                        System.out.println("Contact updated.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        contacts.remove(name);
                        System.out.println("Contact deleted.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 5:
                    System.out.println("All Contacts:");
                    for (String key : contacts.keySet()) {
                        System.out.println(key + " : " + contacts.get(key));
                    }
                    break;

                case 6:
                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.println("Contact exists.");
                    } else {
                        System.out.println("Contact does not exist.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}