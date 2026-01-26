package exam26;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeService {
    List<Employee> employeeList = new ArrayList<>();
    Map<Integer, Employee> employeeMap = new HashMap<>();
    Scanner scanner = new Scanner(System.in);
    public void addEmployee() {
        try{
            System.out.println("Enter id: ");
            int id = Integer.parseInt(scanner.nextLine());
            if (employeeMap.containsKey(id)) {
                throw new DuplicateIdException("Employee with ID " + id + " already exists!");
            }
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Department: ");
            String dept = scanner.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(scanner.nextLine());

            Employee newEmp = new Employee(id, name, dept, salary);

            employeeList.add(newEmp);
            employeeMap.put(id, newEmp);

            System.out.println("Employee successfull");
        }
        catch (DuplicateIdException e) {
            System.out.println(e.getMessage());
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
        }
    }
    public void showAllEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("There are no employees.");
        }else{
            System.out.println("There are " + employeeList.size() + " employees.");
            for (Employee emp : employeeList) {
                System.out.println(emp);
            }
        }

    }
    void removeEmployee() {
        try {
            System.out.print("Enter ID to remove: ");
            int id = Integer.parseInt(scanner.nextLine());

            if (!employeeMap.containsKey(id)) {
                System.out.println("Error: Employee with ID " + id + " not found.");
                return;
            }

            Employee empToRemove = employeeMap.get(id);


            employeeList.remove(empToRemove);
            employeeMap.remove(id);

            System.out.println("Employee removed successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format.");
        }
    }
     void sortEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No data to sort.");
            return;
        }

        System.out.println("1. By (ASC)");
        System.out.println("2. By (DESC)");
        System.out.println("3. By Department, then Name (ASC)");
        System.out.print("Choose sort type: ");

        try {
            int sortChoice = Integer.parseInt(scanner.nextLine());

            switch (sortChoice) {
                case 1:
                    employeeList.sort(Comparator.comparing(Employee::getName));
                    System.out.println("Sorted  Name.");
                    break;
                case 2:
                    employeeList.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
                    System.out.println("Sorted by Salary (Desc).");
                    break;
                case 3:
                    employeeList.sort(Comparator.comparing(Employee::getDepartment)
                            .thenComparing(Employee::getName));
                    System.out.println("Sorted by Dept - Name.");
                    break;
                default:
                    System.out.println("Invalid sort option.");
                    return;
            }
            showAllEmployees();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
    void searchEmployee() {
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name (Partial)");
        System.out.print("Choose search type: ");

        try {
            int searchChoice = Integer.parseInt(scanner.nextLine());

            if (searchChoice == 1) {
                System.out.print("Enter ID: ");
                int id = Integer.parseInt(scanner.nextLine());

                Optional<Employee> result = employeeList.stream()
                        .filter(e -> e.getId() == id)
                        .findFirst();

                if (result.isPresent()) {
                    System.out.println("Found: " + result.get());
                } else {
                    System.out.println("Employee not found.");
                }

            } else if (searchChoice == 2) {
                System.out.print("Enter Name (or part of it): ");
                String query = scanner.nextLine().toLowerCase();
                List<Employee> results = employeeList.stream()
                        .filter(e -> e.getName().toLowerCase().contains(query))
                        .collect(Collectors.toList());

                if (results.isEmpty()) {
                    System.out.println("No matches found.");
                } else {
                    results.forEach(System.out::println);
                }
            } else {
                System.out.println("Invalid search option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
     void salaryAnalytics() {
        if (employeeList.isEmpty()) {
            System.out.println("Not enough data for analytics.");
            return;
        }

        System.out.println("\n--- Salary Analytics (Stream API) ---");

        employeeList.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .ifPresent(avg -> System.out.printf("Average Salary:", avg));

        employeeList.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .ifPresent(emp -> System.out.println("Highest Salary Employee: " + emp));

        System.out.println("Top 3 Highest Salaries:");
        employeeList.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .forEach(System.out::println);
    }
}
