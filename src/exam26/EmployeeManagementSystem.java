package exam26;

import exam.StudentService;

import java.util.*;
import java.util.stream.Collectors;



public class EmployeeManagementSystem {
    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeService();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. Show All Employees");
            System.out.println("4. Sort Employees");
            System.out.println("5. Search Employee");
            System.out.println("6. Salary Analytics (Stream API)");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");


            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: employeeService.addEmployee();;
                    case 2: employeeService.removeEmployee();
                    case 3: employeeService.showAllEmployees();
                    case 4: employeeService.sortEmployees();
                    case 5: employeeService.searchEmployee();
                    case 6: employeeService.salaryAnalytics();
                    case 7:
                        System.out.println("Exiting system...");
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            }
        }
    }
}

