package taskManager;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        while (true) {
            System.out.println("\n====== TASK MANAGER ======");
            System.out.println("1. Add task");
            System.out.println("2. Remove task");
            System.out.println("3. Update task");
            System.out.println("4. Mark task completed");
            System.out.println("5. Show all tasks");
            System.out.println("6. Search tasks");
            System.out.println("7. Clear all tasks");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.println("Enter title");
                String title = sc.nextLine();
                System.out.println("Enter description");
                String description = sc.nextLine();
                taskManager.addTask(title, description);
            } else if (choice == 2) {
                System.out.println("Enter task id");
                int taskId = Integer.parseInt(sc.nextLine());
                taskManager.removeTask(taskId);
            } else if (choice == 3) {
                System.out.println("Enter task id");
                int taskId = Integer.parseInt(sc.nextLine());
                System.out.println("Enter title");
                String title = sc.nextLine();
                System.out.println("Enter description");
                String description = sc.nextLine();
                taskManager.updatedTask(taskId, title, description);
            } else if (choice == 4) {
                System.out.println("Enter task id");
                Integer taskId = Integer.parseInt(sc.nextLine());
                taskManager.markCompleted(taskId);
            } else if (choice == 5) {
                List<Task> allTasks = taskManager.getAllTasks();
                if (allTasks.isEmpty()) {
                    System.out.println("There are no tasks");
                } else {
                    for (Task task : allTasks) {
                        System.out.println(task);
                    }
                }
            } else if (choice == 6) {
                System.out.println("Enter keyword");
                String keyword = sc.nextLine();
                List<Task> search = taskManager.search(keyword);
                if (search.isEmpty()) {
                    System.out.println("There are no matching tasks");
                } else {
                    for (Task task : search) {
                        System.out.println(task);
                    }
                }
            } else if (choice == 7) {
                System.out.println("Are you sure you want to clear? (yes/no)");
                String answer = sc.nextLine();
                if (answer.equalsIgnoreCase("yes")) {
                    taskManager.clearAll();
                } else return;
            } else if (choice == 8) {
                return;
            }
        }
    }
}
