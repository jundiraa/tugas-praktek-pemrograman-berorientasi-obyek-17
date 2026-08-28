import java.util.ArrayList;

public class Database {
    private ArrayList<Task> tasks;

    public Database() {
        tasks = new ArrayList<Task>();
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void editTask(int index, Task task) {
        tasks.set(index, task);
    }

    public void deleteTask(int index) {
        tasks.remove(index);
    }

    public void displayTasks() {
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            System.out.println("Task " + (i + 1) + ": " + task.getTitle());
            System.out.println("Description: " + task.getDescription());
        }
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void printTasks() {
        for (Task task : tasks) {
            System.out.println("Task: " + task.getTitle());
            System.out.println("Description: " + task.getDescription());
        }
    }

    public void removeTask(int index) {
        tasks.remove(index);
    }
}
