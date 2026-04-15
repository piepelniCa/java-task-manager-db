package com.tadas;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DatabaseManager.createTable();

        while (true) {
            System.out.println("\n--- TASK MANAGER DB ---");
            System.out.println("1. Add task");
            System.out.println("2. View tasks");
            System.out.println("3. Mark task as done");
            System.out.println("4. Remove task");
            System.out.println("5. Exit");
            System.out.println("6. Edit task title");
            System.out.println("7. Show completed tasks");
            System.out.println("8. Show not completed tasks");

            System.out.print("Choose option: ");
            String input = scanner.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 8.");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter task: ");
                String title = scanner.nextLine().trim();

                if (title.isEmpty()) {
                    System.out.println("Task cannot be empty.");
                    continue;
                }

                if (title.length() > 50) {
                    System.out.println("Task is too long. Max 50 characters.");
                    continue;
                }

                DatabaseManager.addTask(title);
                System.out.println("Task added!");

            } else if (choice == 2) {
                ArrayList<Task> tasks = DatabaseManager.getAllTasks();

                if (tasks.isEmpty()) {
                    System.out.println("No tasks found.");
                } else {
                    System.out.println("\nYour tasks:");
                    for (Task task : tasks) {
                        String status = task.done ? "[DONE]" : "[NOT DONE]";
                        System.out.println(task.id + ". " + status + " " + task.title);
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter task ID to mark as done: ");
                String doneInput = scanner.nextLine();

                int id;
                try {
                    id = Integer.parseInt(doneInput);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                DatabaseManager.markTaskAsDone(id);

            } else if (choice == 4) {
                System.out.print("Enter task ID to remove: ");
                String removeInput = scanner.nextLine();

                int id;
                try {
                    id = Integer.parseInt(removeInput);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                DatabaseManager.deleteTask(id);

            } else if (choice == 5) {
                System.out.println("Goodbye!");
                break;

            } else if (choice == 6) {
                System.out.print("Enter task ID to edit: ");
                String editInput = scanner.nextLine();

                int id;
                try {
                    id = Integer.parseInt(editInput);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                System.out.print("Enter new task title: ");
                String newTitle = scanner.nextLine().trim();

                if (newTitle.isEmpty()) {
                    System.out.println("Task title cannot be empty.");
                    continue;
                }

                if (newTitle.length() > 50) {
                    System.out.println("Task is too long. Max 50 characters.");
                    continue;
                }

                DatabaseManager.updateTaskTitle(id, newTitle);

            } else if (choice == 7) {
                ArrayList<Task> tasks = DatabaseManager.getCompletedTasks();

                if (tasks.isEmpty()) {
                    System.out.println("No completed tasks found.");
                } else {
                    System.out.println("\nCompleted tasks:");
                    for (Task task : tasks) {
                        System.out.println(task.id + ". [DONE] " + task.title);
                    }
                }

            } else if (choice == 8) {
                ArrayList<Task> tasks = DatabaseManager.getNotCompletedTasks();

                if (tasks.isEmpty()) {
                    System.out.println("No not completed tasks found.");
                } else {
                    System.out.println("\nNot completed tasks:");
                    for (Task task : tasks) {
                        System.out.println(task.id + ". [NOT DONE] " + task.title);
                    }
                }

            } else {
                System.out.println("Invalid option!");
            }
        }

        scanner.close();
    }
}