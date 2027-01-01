// TaskTracker.java
import java.util.ArrayList;
import java.util.Scanner;

public class TaskTracker {
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    //Adding tasks
    public static void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();
        tasks.add(new Task(title, description));
        System.out.println("Task added!\n");
    }
    //View tasks
    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.\n");
            return;
        }
        System.out.println("All Tasks:");
        
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + tasks.get(i));
        }
        System.out.println();
    }
    private static int readTaskIndex() {
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value > 0 ? value - 1 : -1;
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
    //complete task
    public static void completeTask() {
        viewTasks();
        if (tasks.isEmpty()) return;
        System.out.print("Enter task number to mark as complete: ");
        int index = readTaskIndex();
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markComplete();
            System.out.println("Task marked as complete!\n");
        } else {
            System.out.println("Invalid task number.\n");
        }
    }
    //delete task
    public static void deleteTask() {
        viewTasks();
        if (tasks.isEmpty()) return;
        System.out.print("Enter task number to delete: ");
        int index = readTaskIndex();

        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("Task deleted!\n");
        } else {
            System.out.println("Invalid task number.\n");
        }
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("📌 Task Tracker Menu:");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();
            System.out.println();

        switch (choice) {
            case "1": addTask(); break;
            case "2": viewTasks(); break;
            case "3": completeTask(); break;
            case "4": deleteTask(); break;
            case "5": System.out.println("👋 Exiting Task Tracker."); return;
            default: System.out.println("⚠️ Invalid choice. Try again.\n");
        }
    }
}

}
