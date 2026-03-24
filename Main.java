import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWELCOME TO SMART DESKTOP TASK SCHEDULER & PRODUCTIVITY ANALYZER");
            System.out.println("\n1. Add Task");
            System.out.println("2. View Scheduled Tasks");
            System.out.println("3. Update Status");
            System.out.println("4. Delete Task");
            System.out.println("5. Start Time Tracking");
            System.out.println("6. Stop Time Tracking");
            System.out.println("7. View Report");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Task ID: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("Task Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Priority (1-High,2-Med,3-Low): ");
                    int priority = Integer.parseInt(scanner.nextLine());

                    System.out.print("Deadline (YYYY-MM-DD): ");
                    String date = scanner.nextLine();

                    manager.addTask(id, name, priority, date);
                    break;

                case 2:
                    List<Task> tasks = manager.scheduleTasks();
                    tasks.forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("Task ID: ");
                    int num = Integer.parseInt(scanner.nextLine());
                    System.out.println("Choose one - \n Pending \n In Progress \n Completed\n");
                    String str = scanner.nextLine();
                    manager.updateStatus(
                            num,
                            str
                    );
                    break;

                case 4:
                    System.out.print("Task ID: ");
                    manager.deleteTask(Integer.parseInt(scanner.nextLine()));
                    break;

                case 5:
                    System.out.print("Task ID: ");
                    manager.startTimeTrack(Integer.parseInt(scanner.nextLine()));
                    break;

                case 6:
                    System.out.print("Task ID: ");
                    manager.stopTimeTrack(Integer.parseInt(scanner.nextLine()));
                    break;

                case 7:
                    Report report = new Report(manager.getTasks());
                    report.displayReport();
                    break;

                case 8:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}