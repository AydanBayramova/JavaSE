package taskManager;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    ArrayList<Task> tasks = new ArrayList<>();
    Integer nextId = 1;


    public void addTask(String title, String description) {
        Task task = new Task(nextId++, title, description, false);
        tasks.add(task);
    }

    public void removeTask(Integer id) {
        Task task = getTask(id);
        if (task == null) {
            System.out.println("Task not found");
        } else {
            tasks.remove(task);
        }
    }

    public void updatedTask(Integer id, String title, String description) {
        Task task = getTask(id);
        if (task == null) {
            System.out.println("Task not found");
        } else {
            task.setTitle(title);
            task.setDescription(description);
        }

    }

    public void markCompleted(Integer id) {
        Task task = getTask(id);
        if (task == null) {
            System.out.println("Task not found");
        } else {
            task.setCompleted(true);
        }
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public List<Task> search(String keyword) {
        ArrayList<Task> searchedTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || task.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
                searchedTasks.add(task);
            }
        }
        return searchedTasks;
    }

    public void clearAll() {
        tasks.clear();
    }

    private Task getTask(Integer id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }
}
