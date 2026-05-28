import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();
        int choice = 0;

        System.out.println("To-Do List Manager");

        while (choice != 5) {
            System.out.println();
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Clear All Tasks");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 5.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter task: ");
                String task = scanner.nextLine();

                if (task.trim().isEmpty()) {
                    System.out.println("Task cannot be empty.");
                } else {
                    tasks.add(task);
                    System.out.println("Task added.");
                }
            } else if (choice == 2) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks yet.");
                } else {
                    System.out.println("Your Tasks:");

                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                }
            } else if (choice == 3) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks to remove.");
                } else {
                    System.out.print("Enter task number to remove: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid task number.");
                        scanner.nextLine();
                        continue;
                    }

                    int taskNumber = scanner.nextInt();
                    scanner.nextLine();

                    if (taskNumber >= 1 && taskNumber <= tasks.size()) {
                        tasks.remove(taskNumber - 1);
                        System.out.println("Task removed.");
                    } else {
                        System.out.println("Task number not found.");
                    }
                }
            } else if (choice == 4) {
                tasks.clear();
                System.out.println("All tasks cleared.");
            } else if (choice == 5) {
                System.out.println("Goodbye.");
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}
