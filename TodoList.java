import java.util.Scanner;

public class TodoList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Database database = new Database();

        while (true) {
            System.out.println("1. Add task");
            System.out.println("2. Edit task");
            System.out.println("3. Delete task");
            System.out.println("4. Display tasks");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = scanner.next();
                    System.out.print("Enter task description: ");
                    String description = scanner.next();
                    Task task = new Task(title, description);
                    database.addTask(task);
                    break;
                case 2:
                    System.out.print("Enter task number to edit: ");
                    int index = scanner.nextInt() - 1;
                    System.out.print("Enter new task title: ");
                    title = scanner.next();
                    System.out.print("Enter new task description: ");
                    description = scanner.next();
                    task = new Task(title, description);
                    database.editTask(index, task);
                    break;
                case 3:
                    System.out.print("Enter task number to delete: ");
                    index = scanner.nextInt() - 1;
                    database.deleteTask(index);
                    break;
                case 4:
                    database.displayTasks();
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
