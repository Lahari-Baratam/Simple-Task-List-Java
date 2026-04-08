import java.util.ArrayList;
import java.util.Scanner;

// Developed as part of Slashmark Java Internship Task
// Simple Task List Application
// Features: Add, Remove, List, Mark Complete

public class SimpleTaskListApplication {

    public static void main(String[] args) {

        TaskList taskList = new TaskList();

        Scanner scanner = new Scanner(System.in);

        while (true) {

            displayMenu();

            int choice;

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter task name: ");

                    String taskName = scanner.nextLine();

                    taskList.addTask(taskName);

                    break;

                case 2:

                    if (!taskList.isEmpty()) {

                        taskList.listTasks();

                        System.out.print("Enter task number to remove: ");

                        try {

                            int num =
                             Integer.parseInt(scanner.nextLine());

                            if (taskList.isValidTaskNumber(num)) {

                                taskList.removeTask(num);

                            } else {

                                System.out.println("Invalid task number.");
                            }

                        } catch (Exception e) {

                            System.out.println("Enter valid number.");
                        }

                    } else {

                        System.out.println("No tasks available.");
                    }

                    break;

                case 3:

                    if (!taskList.isEmpty()) {

                        taskList.listTasks();

                    } else {

                        System.out.println("No tasks available.");
                    }

                    break;

                case 4:

                    if (!taskList.isEmpty()) {

                        taskList.listTasks();

                        System.out.print(
                        "Enter task number to mark completed: ");

                        try {

                            int num =
                            Integer.parseInt(scanner.nextLine());

                            if (taskList.isValidTaskNumber(num)) {

                                taskList.markCompleted(num);

                            } else {

                                System.out.println("Invalid task number.");
                            }

                        } catch (Exception e) {

                            System.out.println("Enter valid number.");
                        }

                    } else {

                        System.out.println("No tasks available.");
                    }

                    break;

                case 5:

                    System.out.println("Exiting application.");

                    scanner.close();

                    return;

                default:

                    System.out.println("Invalid option.");
            }
        }
    }

    // Displays menu
    private static void displayMenu() {

        System.out.println("\nSimple Task List Application");

        System.out.println("1. Add Task");

        System.out.println("2. Remove Task");

        System.out.println("3. List Tasks");

        System.out.println("4. Mark Task Completed");

        System.out.println("5. Quit");

        System.out.print("Select option: ");
    }
}

// TaskList class handles task operations
class TaskList {

    private ArrayList<String> tasks = new ArrayList<>();

    private ArrayList<Boolean> completed = new ArrayList<>();

    // Add task
    public void addTask(String name) {

        tasks.add(name);

        completed.add(false);

        System.out.println("Task added.");
    }

    // Remove task
    public void removeTask(int taskNumber) {

        tasks.remove(taskNumber - 1);

        completed.remove(taskNumber - 1);

        System.out.println("Task removed.");
    }

    // Display tasks
    public void listTasks() {

        for (int i = 0; i < tasks.size(); i++) {

            String status;

            if (completed.get(i)) {

                status = "[Completed] ";

            } else {

                status = "[Pending] ";
            }

            System.out.println((i + 1) + ". "
             + status + tasks.get(i));
        }
    }

    // Mark completed
    public void markCompleted(int taskNumber) {

        completed.set(taskNumber - 1, true);

        System.out.println("Task marked completed.");
    }

    // Check empty
    public boolean isEmpty() {

        return tasks.isEmpty();
    }

    // Validate task number
    public boolean isValidTaskNumber(int taskNumber) {

        return taskNumber >= 1 && taskNumber <= tasks.size();
    }
}