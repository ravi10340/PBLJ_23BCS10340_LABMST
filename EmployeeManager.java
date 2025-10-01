import java.util.*;

class IdNotFoundException extends Exception {
    IdNotFoundException(String msg) {
        super(msg);
    }
}

public class EmployeeManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> employees = new HashMap<>();

        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. Get Employee by ID");
            System.out.println("3. Display All Employees");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Adding employees...");
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    employees.put(id, name);
                    break;

                case 2:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    try {
                        if (!employees.containsKey(searchId)) {
                            throw new IdNotFoundException("Error: Employee ID not found!");
                        }
                        System.out.println("Name for ID " + searchId + ": " + employees.get(searchId));
                    } catch (IdNotFoundException e) {
                        System.out.println("Name for ID " + searchId + ": " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Employee Map: " + employees);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
