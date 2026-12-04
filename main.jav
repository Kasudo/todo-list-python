import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "tasks.txt";
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadTasks();

        while (true) {
            System.out.println("\n1. View tasks");
            System.out.println("2. Add task");
            System.out.println("3. Mark task as done");
            System.out.println("4. Delete task");
            System.out.println("5. Exit");
            System.out.print("\nChoose an option (1-5): ");
            
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": showTasks(); break;
                case "2": addTask(); break;
                case "3": markDone(); break;
                case "4": deleteTask(); break;
                case "5": System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("\nYour to-do list is empty.");
            return;
        }
        System.out.println("\n--- Your To-Do List ---");
        for (int i = 0; i < tasks.size(); i++) {
            String status = tasks.get(i).isDone() ? "✔" : " ";
            System.out.println((i + 1) + ". [" + status + "] " + tasks.get(i).getTitle());
        }
    }

    private static void addTask() {
        System.out.print("Enter task description: ");
        String title = sc.nextLine().trim();
        if (!title.isEmpty()) {
            tasks.add(new Task(title, false));
            saveTasks();
            System.out.println("Task added.");
        } else {
            System.out.println("Task cannot be empty.");
        }
    }

    private static void markDone() {
        showTasks();
        if (!tasks.isEmpty()) {
            System.out.print("\nEnter task number to mark done: ");
            try {
                int num = Integer.parseInt(sc.nextLine());
                if (num >= 1 && num <= tasks.size()) {
                    tasks.get(num - 1).setDone(true);
                    saveTasks();
                    System.out.println("Task marked as done.");
                } else {
                    System.out.println("Invalid task number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void deleteTask() {
        showTasks();
        if (!tasks.isEmpty()) {
            System.out.print("\nEnter task number to delete: ");
            try {
                int num = Integer.parseInt(sc.nextLine());
                if (num >= 1 && num <= tasks.size()) {
                    Task removed = tasks.remove(num - 1);
                    saveTasks();
                    System.out.println("Deleted: " + removed.getTitle());
                } else {
                    System.out.println("Invalid task number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // --- GESTION DES FICHIERS (Le remplacement du JSON) ---
    private static void loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 2) {
                    tasks.add(new Task(parts[0], Boolean.parseBoolean(parts[1])));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks.");
        }
    }

    private static void saveTasks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                bw.write(t.toFileFormat());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }
}