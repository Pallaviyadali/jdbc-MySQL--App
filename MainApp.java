import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        DatabaseConnection.initializeTable();
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Employee CRUD Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());
                    dao.addEmployee(new Employee(0, name, dept, salary));
                    break;
                case 2:
                    List<Employee> employees = dao.getAllEmployees();
                    if (employees.isEmpty()) System.out.println("No employees found.");
                    else employees.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    System.out.print("New Name: ");
                    String uName = sc.nextLine();
                    System.out.print("New Department: ");
                    String uDept = sc.nextLine();
                    System.out.print("New Salary: ");
                    double uSalary = Double.parseDouble(sc.nextLine());
                    dao.updateEmployee(updateId, uName, uDept, uSalary);
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    int delId = Integer.parseInt(sc.nextLine());
                    dao.deleteEmployee(delId);
                    break;
                case 5:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
