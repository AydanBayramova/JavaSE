package studentManager;

import java.util.List;
import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        while (true) {
            System.out.println("\n====== STUDENT MANAGER ======");
            System.out.println("1. Add student");
            System.out.println("2. Remove student");
            System.out.println("3. Update student");
            System.out.println("4. Deactivate student");
            System.out.println("5. Show all students");
            System.out.println("6. Search students");
            System.out.println("7. Clear all");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.println("Enter name:");
                    String name = sc.nextLine();

                    System.out.println("Enter group:");
                    String group = sc.nextLine();

                    System.out.println("Enter score:");
                    double score = sc.nextDouble();
                    sc.nextLine();

                    sm.addStudent(name, group, score);
                    break;

                case 2:
                    System.out.println("Enter id:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    sm.removeStudent(id);
                    break;

                case 3:
                    System.out.println("Enter id:");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter new name:");
                    name = sc.nextLine();

                    System.out.println("Enter new group:");
                    group = sc.nextLine();

                    System.out.println("Enter new score:");
                    score = sc.nextDouble();
                    sc.nextLine();

                    sm.updateStudent(id, name, group, score);
                    break;

                case 4:
                    System.out.println("Enter id:");
                    id = sc.nextInt();
                    sc.nextLine();

                    sm.deactivateStudent(id);
                    break;

                case 5:
                    for (Student s : sm.showAll()) {
                        System.out.println(s);
                    }
                    break;

                case 6:
                    System.out.println("Enter keyword:");
                    String keyword = sc.nextLine();

                    List<Student> result = sm.search(keyword);
                    for (Student s : result) {
                        System.out.println(s);
                    }
                    break;

                case 7:
                    sm.clearAll();
                    System.out.println("All students cleared");
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
